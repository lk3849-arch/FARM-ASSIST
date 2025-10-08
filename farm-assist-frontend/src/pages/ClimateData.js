import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Form, Button, Alert, Spinner, Table } from 'react-bootstrap';
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import axios from 'axios';

const ClimateData = () => {
  const [climateData, setClimateData] = useState([]);
  const [currentWeather, setCurrentWeather] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [selectedLocation, setSelectedLocation] = useState('Delhi');
  const [formData, setFormData] = useState({
    location: '',
    temperature: '',
    humidity: '',
    rainfall: '',
    windSpeed: '',
    soilMoisture: '',
    season: 'SUMMER'
  });

  const locations = ['Delhi', 'Mumbai', 'Chennai', 'Kolkata', 'Bangalore', 'Hyderabad'];
  const seasons = ['SPRING', 'SUMMER', 'MONSOON', 'AUTUMN', 'WINTER'];

  useEffect(() => {
    fetchClimateData();
    fetchCurrentWeather();
  }, [selectedLocation]);

  const fetchClimateData = async () => {
    setLoading(true);
    try {
      const response = await axios.get(`/api/climate/data/location/${selectedLocation}`);
      setClimateData(response.data);
      setError('');
    } catch (error) {
      setError('Failed to fetch climate data');
      console.error('Error fetching climate data:', error);
    } finally {
      setLoading(false);
    }
  };

  const fetchCurrentWeather = async () => {
    try {
      const response = await axios.get(`/api/climate/current/${selectedLocation}`);
      setCurrentWeather(response.data);
    } catch (error) {
      console.error('Error fetching current weather:', error);
    }
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      const response = await axios.post('/api/climate/data', formData);
      setSuccess('Climate data saved successfully!');
      setError('');
      setFormData({
        location: '',
        temperature: '',
        humidity: '',
        rainfall: '',
        windSpeed: '',
        soilMoisture: '',
        season: 'SUMMER'
      });
      fetchClimateData();
    } catch (error) {
      setError('Failed to save climate data');
      setSuccess('');
      console.error('Error saving climate data:', error);
    } finally {
      setLoading(false);
    }
  };

  const formatChartData = () => {
    return climateData.slice(0, 10).map(data => ({
      date: new Date(data.recordedDate).toLocaleDateString(),
      temperature: data.temperature,
      humidity: data.humidity,
      rainfall: data.rainfall
    }));
  };

  return (
    <Container className="py-4">
      <Row className="mb-4">
        <Col>
          <h2>
            <i className="fas fa-cloud-sun me-2"></i>
            Climate Data Management
          </h2>
          <p className="text-muted">Monitor and record climate conditions for better farming decisions</p>
        </Col>
      </Row>

      {error && <Alert variant="danger">{error}</Alert>}
      {success && <Alert variant="success">{success}</Alert>}

      <Row>
        {/* Current Weather Widget */}
        <Col md={4} className="mb-4">
          <Card className="weather-card">
            <Card.Body>
              <h5 className="mb-3">
                <i className="fas fa-thermometer-half me-2"></i>
                Current Weather
              </h5>
              <Form.Select 
                value={selectedLocation} 
                onChange={(e) => setSelectedLocation(e.target.value)}
                className="mb-3"
              >
                {locations.map(location => (
                  <option key={location} value={location}>{location}</option>
                ))}
              </Form.Select>
              {currentWeather ? (
                <>
                  <div className="mb-2">
                    <strong>Temperature:</strong> {currentWeather.temperature?.toFixed(1)}°C
                  </div>
                  <div className="mb-2">
                    <strong>Humidity:</strong> {currentWeather.humidity?.toFixed(1)}%
                  </div>
                  <div className="mb-2">
                    <strong>Rainfall:</strong> {currentWeather.rainfall?.toFixed(1)}mm
                  </div>
                  <div className="mb-2">
                    <strong>Wind Speed:</strong> {currentWeather.windSpeed?.toFixed(1)} km/h
                  </div>
                </>
              ) : (
                <div className="text-center">
                  <Spinner animation="border" size="sm" />
                  <div>Loading weather data...</div>
                </div>
              )}
            </Card.Body>
          </Card>
        </Col>

        {/* Add Climate Data Form */}
        <Col md={8} className="mb-4">
          <div className="form-section">
            <h4 className="mb-3">Record Climate Data</h4>
            <Form onSubmit={handleSubmit}>
              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Location</Form.Label>
                    <Form.Control
                      type="text"
                      name="location"
                      value={formData.location}
                      onChange={handleInputChange}
                      required
                      placeholder="Enter location"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Season</Form.Label>
                    <Form.Select
                      name="season"
                      value={formData.season}
                      onChange={handleInputChange}
                      required
                    >
                      {seasons.map(season => (
                        <option key={season} value={season}>{season}</option>
                      ))}
                    </Form.Select>
                  </Form.Group>
                </Col>
              </Row>
              <Row>
                <Col md={4}>
                  <Form.Group className="mb-3">
                    <Form.Label>Temperature (°C)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="temperature"
                      value={formData.temperature}
                      onChange={handleInputChange}
                      required
                      placeholder="e.g., 25.5"
                    />
                  </Form.Group>
                </Col>
                <Col md={4}>
                  <Form.Group className="mb-3">
                    <Form.Label>Humidity (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="humidity"
                      value={formData.humidity}
                      onChange={handleInputChange}
                      required
                      placeholder="e.g., 75.0"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
                <Col md={4}>
                  <Form.Group className="mb-3">
                    <Form.Label>Rainfall (mm)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="rainfall"
                      value={formData.rainfall}
                      onChange={handleInputChange}
                      required
                      placeholder="e.g., 50.0"
                      min="0"
                    />
                  </Form.Group>
                </Col>
              </Row>
              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Wind Speed (km/h)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="windSpeed"
                      value={formData.windSpeed}
                      onChange={handleInputChange}
                      placeholder="e.g., 15.0"
                      min="0"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Soil Moisture (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="soilMoisture"
                      value={formData.soilMoisture}
                      onChange={handleInputChange}
                      placeholder="e.g., 60.0"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
              </Row>
              <Button type="submit" variant="primary" disabled={loading}>
                {loading ? (
                  <>
                    <Spinner animation="border" size="sm" className="me-2" />
                    Saving...
                  </>
                ) : (
                  'Save Climate Data'
                )}
              </Button>
            </Form>
          </div>
        </Col>
      </Row>

      {/* Climate Trends Chart */}
      <Row className="mb-4">
        <Col>
          <div className="chart-container">
            <h4 className="mb-3">Climate Trends - {selectedLocation}</h4>
            {climateData.length > 0 ? (
              <ResponsiveContainer width="100%" height={400}>
                <LineChart data={formatChartData()}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis />
                  <Tooltip />
                  <Legend />
                  <Line type="monotone" dataKey="temperature" stroke="#ff7300" name="Temperature (°C)" />
                  <Line type="monotone" dataKey="humidity" stroke="#8884d8" name="Humidity (%)" />
                  <Line type="monotone" dataKey="rainfall" stroke="#82ca9d" name="Rainfall (mm)" />
                </LineChart>
              </ResponsiveContainer>
            ) : (
              <div className="text-center py-5">
                <i className="fas fa-chart-line fa-3x text-muted mb-3"></i>
                <p className="text-muted">No climate data available for visualization</p>
              </div>
            )}
          </div>
        </Col>
      </Row>

      {/* Climate Data Table */}
      <Row>
        <Col>
          <div className="form-section">
            <h4 className="mb-3">Recent Climate Records - {selectedLocation}</h4>
            {loading ? (
              <div className="loading-spinner">
                <Spinner animation="border" />
              </div>
            ) : climateData.length > 0 ? (
              <Table striped bordered hover responsive>
                <thead>
                  <tr>
                    <th>Date</th>
                    <th>Season</th>
                    <th>Temperature (°C)</th>
                    <th>Humidity (%)</th>
                    <th>Rainfall (mm)</th>
                    <th>Wind Speed (km/h)</th>
                    <th>Soil Moisture (%)</th>
                  </tr>
                </thead>
                <tbody>
                  {climateData.map((data) => (
                    <tr key={data.id}>
                      <td>{new Date(data.recordedDate).toLocaleDateString()}</td>
                      <td>
                        <span className="badge bg-secondary">{data.season}</span>
                      </td>
                      <td>{data.temperature?.toFixed(1)}</td>
                      <td>{data.humidity?.toFixed(1)}</td>
                      <td>{data.rainfall?.toFixed(1)}</td>
                      <td>{data.windSpeed?.toFixed(1)}</td>
                      <td>{data.soilMoisture?.toFixed(1)}</td>
                    </tr>
                  ))}
                </tbody>
              </Table>
            ) : (
              <div className="text-center py-5">
                <i className="fas fa-database fa-3x text-muted mb-3"></i>
                <p className="text-muted">No climate data records found for {selectedLocation}</p>
              </div>
            )}
          </div>
        </Col>
      </Row>
    </Container>
  );
};

export default ClimateData;
