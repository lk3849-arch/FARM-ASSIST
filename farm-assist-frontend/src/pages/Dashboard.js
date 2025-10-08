import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Spinner, Alert } from 'react-bootstrap';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer, LineChart, Line, PieChart, Pie, Cell } from 'recharts';
import axios from 'axios';

const Dashboard = () => {
  const [stats, setStats] = useState({
    totalCrops: 0,
    climateRecords: 0,
    soilAnalyses: 0,
    recommendations: 0
  });
  const [climateData, setClimateData] = useState([]);
  const [soilData, setSoilData] = useState([]);
  const [recommendations, setRecommendations] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  const COLORS = ['#0088FE', '#00C49F', '#FFBB28', '#FF8042', '#8884D8'];

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    setLoading(true);
    try {
      // Fetch climate data
      const climateResponse = await axios.get('/api/climate/data');
      setClimateData(climateResponse.data);

      // Fetch soil analyses
      const soilResponse = await axios.get('/api/soil/analysis');
      setSoilData(soilResponse.data);

      // Fetch recommendations for farmer 1 (demo)
      try {
        const recommendationsResponse = await axios.get('/api/recommendations/farmer/1');
        setRecommendations(recommendationsResponse.data);
      } catch (err) {
        // Recommendations might not exist yet
        setRecommendations([]);
      }

      // Calculate stats
      setStats({
        totalCrops: 6, // From initialized data
        climateRecords: climateResponse.data.length,
        soilAnalyses: soilResponse.data.length,
        recommendations: recommendations.length
      });

      setError('');
    } catch (error) {
      setError('Failed to load dashboard data');
      console.error('Error fetching dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  const formatClimateChartData = () => {
    // Group climate data by location and get averages
    const locationData = {};
    climateData.forEach(data => {
      if (!locationData[data.location]) {
        locationData[data.location] = {
          location: data.location,
          temperatures: [],
          humidity: [],
          rainfall: []
        };
      }
      locationData[data.location].temperatures.push(data.temperature);
      locationData[data.location].humidity.push(data.humidity);
      locationData[data.location].rainfall.push(data.rainfall);
    });

    return Object.values(locationData).map(data => ({
      location: data.location,
      avgTemp: (data.temperatures.reduce((a, b) => a + b, 0) / data.temperatures.length).toFixed(1),
      avgHumidity: (data.humidity.reduce((a, b) => a + b, 0) / data.humidity.length).toFixed(1),
      avgRainfall: (data.rainfall.reduce((a, b) => a + b, 0) / data.rainfall.length).toFixed(1)
    }));
  };

  const formatSoilTypeData = () => {
    const soilTypeCounts = {};
    soilData.forEach(analysis => {
      soilTypeCounts[analysis.soilType] = (soilTypeCounts[analysis.soilType] || 0) + 1;
    });
    
    return Object.entries(soilTypeCounts).map(([type, count]) => ({
      name: type,
      value: count
    }));
  };

  const formatFertilityTrendData = () => {
    return soilData
      .sort((a, b) => new Date(a.analyzedDate) - new Date(b.analyzedDate))
      .slice(-10)
      .map(analysis => ({
        date: new Date(analysis.analyzedDate).toLocaleDateString(),
        fertility: analysis.fertilityScore?.toFixed(1) || 0,
        location: analysis.location
      }));
  };

  const getTopRecommendations = () => {
    return recommendations
      .sort((a, b) => b.recommendationScore - a.recommendationScore)
      .slice(0, 5);
  };

  if (loading) {
    return (
      <Container className="py-4">
        <div className="loading-spinner">
          <Spinner animation="border" />
          <div className="mt-2">Loading dashboard...</div>
        </div>
      </Container>
    );
  }

  return (
    <Container className="py-4">
      <Row className="mb-4">
        <Col>
          <h2>
            <i className="fas fa-tachometer-alt me-2"></i>
            Farm Assist Dashboard
          </h2>
          <p className="text-muted">Overview of your farming data and insights</p>
        </Col>
      </Row>

      {error && <Alert variant="danger">{error}</Alert>}

      {/* Statistics Cards */}
      <Row className="mb-4">
        <Col md={3}>
          <div className="dashboard-stat">
            <i className="fas fa-seedling fa-2x text-success mb-2"></i>
            <h3>{stats.totalCrops}</h3>
            <p className="text-muted mb-0">Available Crops</p>
          </div>
        </Col>
        <Col md={3}>
          <div className="dashboard-stat">
            <i className="fas fa-cloud-sun fa-2x text-primary mb-2"></i>
            <h3>{stats.climateRecords}</h3>
            <p className="text-muted mb-0">Climate Records</p>
          </div>
        </Col>
        <Col md={3}>
          <div className="dashboard-stat">
            <i className="fas fa-microscope fa-2x text-warning mb-2"></i>
            <h3>{stats.soilAnalyses}</h3>
            <p className="text-muted mb-0">Soil Analyses</p>
          </div>
        </Col>
        <Col md={3}>
          <div className="dashboard-stat">
            <i className="fas fa-lightbulb fa-2x text-info mb-2"></i>
            <h3>{stats.recommendations}</h3>
            <p className="text-muted mb-0">Recommendations</p>
          </div>
        </Col>
      </Row>

      {/* Charts Row 1 */}
      <Row className="mb-4">
        <Col lg={8}>
          <div className="chart-container">
            <h4 className="mb-3">Climate Data by Location</h4>
            {formatClimateChartData().length > 0 ? (
              <ResponsiveContainer width="100%" height={350}>
                <BarChart data={formatClimateChartData()}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="location" />
                  <YAxis />
                  <Tooltip />
                  <Legend />
                  <Bar dataKey="avgTemp" fill="#ff7300" name="Avg Temperature (°C)" />
                  <Bar dataKey="avgHumidity" fill="#8884d8" name="Avg Humidity (%)" />
                  <Bar dataKey="avgRainfall" fill="#82ca9d" name="Avg Rainfall (mm)" />
                </BarChart>
              </ResponsiveContainer>
            ) : (
              <div className="text-center py-5">
                <p className="text-muted">No climate data available</p>
              </div>
            )}
          </div>
        </Col>
        <Col lg={4}>
          <div className="chart-container">
            <h4 className="mb-3">Soil Type Distribution</h4>
            {formatSoilTypeData().length > 0 ? (
              <ResponsiveContainer width="100%" height={350}>
                <PieChart>
                  <Pie
                    data={formatSoilTypeData()}
                    cx="50%"
                    cy="50%"
                    labelLine={false}
                    label={({ name, percent }) => `${name} ${(percent * 100).toFixed(0)}%`}
                    outerRadius={100}
                    fill="#8884d8"
                    dataKey="value"
                  >
                    {formatSoilTypeData().map((entry, index) => (
                      <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                    ))}
                  </Pie>
                  <Tooltip />
                </PieChart>
              </ResponsiveContainer>
            ) : (
              <div className="text-center py-5">
                <p className="text-muted">No soil data available</p>
              </div>
            )}
          </div>
        </Col>
      </Row>

      {/* Charts Row 2 */}
      <Row className="mb-4">
        <Col lg={8}>
          <div className="chart-container">
            <h4 className="mb-3">Soil Fertility Trends</h4>
            {formatFertilityTrendData().length > 0 ? (
              <ResponsiveContainer width="100%" height={300}>
                <LineChart data={formatFertilityTrendData()}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis domain={[0, 100]} />
                  <Tooltip />
                  <Legend />
                  <Line 
                    type="monotone" 
                    dataKey="fertility" 
                    stroke="#28a745" 
                    name="Fertility Score (%)"
                    strokeWidth={3}
                  />
                </LineChart>
              </ResponsiveContainer>
            ) : (
              <div className="text-center py-5">
                <p className="text-muted">No fertility trend data available</p>
              </div>
            )}
          </div>
        </Col>
        <Col lg={4}>
          <div className="chart-container">
            <h4 className="mb-3">Top Crop Recommendations</h4>
            {getTopRecommendations().length > 0 ? (
              <div>
                {getTopRecommendations().map((rec, index) => (
                  <Card key={index} className="mb-2 recommendation-card">
                    <Card.Body className="py-2">
                      <div className="d-flex justify-content-between align-items-center">
                        <div>
                          <h6 className="mb-1">{rec.crop.name}</h6>
                          <small className="text-muted">
                            Score: {rec.recommendationScore?.toFixed(1)}%
                          </small>
                        </div>
                        <div className="text-end">
                          <div className="progress" style={{ width: '80px', height: '8px' }}>
                            <div 
                              className="progress-bar bg-success"
                              style={{ width: `${rec.recommendationScore}%` }}
                            ></div>
                          </div>
                        </div>
                      </div>
                    </Card.Body>
                  </Card>
                ))}
              </div>
            ) : (
              <div className="text-center py-5">
                <i className="fas fa-seedling fa-3x text-muted mb-3"></i>
                <p className="text-muted">No recommendations yet</p>
                <small className="text-muted">
                  Visit the Crop Recommendations page to get started
                </small>
              </div>
            )}
          </div>
        </Col>
      </Row>

      {/* Recent Activity */}
      <Row>
        <Col lg={6}>
          <div className="form-section">
            <h4 className="mb-3">Recent Climate Records</h4>
            {climateData.slice(0, 5).length > 0 ? (
              <div>
                {climateData.slice(0, 5).map((data, index) => (
                  <Card key={index} className="mb-2">
                    <Card.Body className="py-2">
                      <div className="d-flex justify-content-between align-items-center">
                        <div>
                          <h6 className="mb-1">{data.location}</h6>
                          <small className="text-muted">
                            {new Date(data.recordedDate).toLocaleDateString()}
                          </small>
                        </div>
                        <div className="text-end">
                          <div className="small">
                            <span className="badge bg-primary me-1">
                              {data.temperature?.toFixed(1)}°C
                            </span>
                            <span className="badge bg-info me-1">
                              {data.humidity?.toFixed(1)}%
                            </span>
                            <span className="badge bg-success">
                              {data.rainfall?.toFixed(1)}mm
                            </span>
                          </div>
                        </div>
                      </div>
                    </Card.Body>
                  </Card>
                ))}
              </div>
            ) : (
              <div className="text-center py-3">
                <p className="text-muted">No recent climate records</p>
              </div>
            )}
          </div>
        </Col>
        <Col lg={6}>
          <div className="form-section">
            <h4 className="mb-3">Recent Soil Analyses</h4>
            {soilData.slice(0, 5).length > 0 ? (
              <div>
                {soilData.slice(0, 5).map((analysis, index) => (
                  <Card key={index} className="mb-2">
                    <Card.Body className="py-2">
                      <div className="d-flex justify-content-between align-items-center">
                        <div>
                          <h6 className="mb-1">{analysis.location}</h6>
                          <small className="text-muted">
                            {new Date(analysis.analyzedDate).toLocaleDateString()}
                          </small>
                        </div>
                        <div className="text-end">
                          <div className="small">
                            <span className="badge bg-secondary me-1">
                              {analysis.soilType}
                            </span>
                            <span className={`badge bg-${analysis.fertilityScore >= 70 ? 'success' : analysis.fertilityScore >= 50 ? 'warning' : 'danger'}`}>
                              {analysis.fertilityScore?.toFixed(1)}%
                            </span>
                          </div>
                        </div>
                      </div>
                    </Card.Body>
                  </Card>
                ))}
              </div>
            ) : (
              <div className="text-center py-3">
                <p className="text-muted">No recent soil analyses</p>
              </div>
            )}
          </div>
        </Col>
      </Row>
    </Container>
  );
};

export default Dashboard;
