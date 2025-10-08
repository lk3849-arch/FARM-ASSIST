import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Form, Button, Alert, Spinner, Badge, ProgressBar } from 'react-bootstrap';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer, PieChart, Pie, Cell } from 'recharts';
import axios from 'axios';

const SoilAnalysis = () => {
  const [soilAnalyses, setSoilAnalyses] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [formData, setFormData] = useState({
    location: '',
    soilType: 'LOAMY',
    phLevel: '',
    nitrogenContent: '',
    phosphorusContent: '',
    potassiumContent: '',
    organicMatter: '',
    moistureContent: '',
    electricalConductivity: '',
    farmerId: 1 // Default farmer ID for demo
  });

  const soilTypes = ['CLAY', 'SANDY', 'LOAMY', 'SILT', 'PEAT', 'CHALK'];
  const COLORS = ['#0088FE', '#00C49F', '#FFBB28', '#FF8042', '#8884D8'];

  useEffect(() => {
    fetchSoilAnalyses();
  }, []);

  const fetchSoilAnalyses = async () => {
    setLoading(true);
    try {
      const response = await axios.get('/api/soil/analysis');
      setSoilAnalyses(response.data);
      setError('');
    } catch (error) {
      setError('Failed to fetch soil analyses');
      console.error('Error fetching soil analyses:', error);
    } finally {
      setLoading(false);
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
      const response = await axios.post('/api/soil/analysis', formData);
      setSuccess('Soil analysis completed successfully!');
      setError('');
      setFormData({
        location: '',
        soilType: 'LOAMY',
        phLevel: '',
        nitrogenContent: '',
        phosphorusContent: '',
        potassiumContent: '',
        organicMatter: '',
        moistureContent: '',
        electricalConductivity: '',
        farmerId: 1
      });
      fetchSoilAnalyses();
    } catch (error) {
      setError('Failed to create soil analysis');
      setSuccess('');
      console.error('Error creating soil analysis:', error);
    } finally {
      setLoading(false);
    }
  };

  const getFertilityColor = (score) => {
    if (score >= 80) return 'success';
    if (score >= 60) return 'warning';
    return 'danger';
  };

  const getFertilityLabel = (score) => {
    if (score >= 80) return 'Excellent';
    if (score >= 60) return 'Good';
    if (score >= 40) return 'Fair';
    return 'Poor';
  };

  const formatNutrientData = () => {
    if (soilAnalyses.length === 0) return [];
    
    const latest = soilAnalyses[0];
    return [
      { name: 'Nitrogen', value: latest.nitrogenContent || 0, optimal: 1.0 },
      { name: 'Phosphorus', value: latest.phosphorusContent || 0, optimal: 0.5 },
      { name: 'Potassium', value: latest.potassiumContent || 0, optimal: 1.2 },
      { name: 'Organic Matter', value: latest.organicMatter || 0, optimal: 5.0 }
    ];
  };

  const formatSoilTypeData = () => {
    const soilTypeCounts = {};
    soilAnalyses.forEach(analysis => {
      soilTypeCounts[analysis.soilType] = (soilTypeCounts[analysis.soilType] || 0) + 1;
    });
    
    return Object.entries(soilTypeCounts).map(([type, count]) => ({
      name: type,
      value: count
    }));
  };

  return (
    <Container className="py-4">
      <Row className="mb-4">
        <Col>
          <h2>
            <i className="fas fa-microscope me-2"></i>
            Soil Analysis & Testing
          </h2>
          <p className="text-muted">Analyze soil composition and get recommendations for optimal crop growth</p>
        </Col>
      </Row>

      {error && <Alert variant="danger">{error}</Alert>}
      {success && <Alert variant="success">{success}</Alert>}

      <Row>
        {/* Soil Analysis Form */}
        <Col lg={6} className="mb-4">
          <div className="form-section">
            <h4 className="mb-3">
              <i className="fas fa-vial me-2"></i>
              New Soil Analysis
            </h4>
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
                      placeholder="Enter farm location"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Soil Type</Form.Label>
                    <Form.Select
                      name="soilType"
                      value={formData.soilType}
                      onChange={handleInputChange}
                      required
                    >
                      {soilTypes.map(type => (
                        <option key={type} value={type}>{type}</option>
                      ))}
                    </Form.Select>
                  </Form.Group>
                </Col>
              </Row>

              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>pH Level (0-14)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="phLevel"
                      value={formData.phLevel}
                      onChange={handleInputChange}
                      required
                      placeholder="e.g., 6.5"
                      min="0"
                      max="14"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Nitrogen Content (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.01"
                      name="nitrogenContent"
                      value={formData.nitrogenContent}
                      onChange={handleInputChange}
                      placeholder="e.g., 0.75"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
              </Row>

              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Phosphorus Content (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.01"
                      name="phosphorusContent"
                      value={formData.phosphorusContent}
                      onChange={handleInputChange}
                      placeholder="e.g., 0.35"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Potassium Content (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.01"
                      name="potassiumContent"
                      value={formData.potassiumContent}
                      onChange={handleInputChange}
                      placeholder="e.g., 1.2"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
              </Row>

              <Row>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Organic Matter (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.01"
                      name="organicMatter"
                      value={formData.organicMatter}
                      onChange={handleInputChange}
                      placeholder="e.g., 3.5"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
                <Col md={6}>
                  <Form.Group className="mb-3">
                    <Form.Label>Moisture Content (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="moistureContent"
                      value={formData.moistureContent}
                      onChange={handleInputChange}
                      placeholder="e.g., 55.0"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
              </Row>

              <Form.Group className="mb-3">
                <Form.Label>Electrical Conductivity (EC)</Form.Label>
                <Form.Control
                  type="number"
                  step="0.01"
                  name="electricalConductivity"
                  value={formData.electricalConductivity}
                  onChange={handleInputChange}
                  placeholder="e.g., 1.5"
                  min="0"
                />
              </Form.Group>

              <Button type="submit" variant="primary" disabled={loading}>
                {loading ? (
                  <>
                    <Spinner animation="border" size="sm" className="me-2" />
                    Analyzing...
                  </>
                ) : (
                  <>
                    <i className="fas fa-search me-2"></i>
                    Analyze Soil
                  </>
                )}
              </Button>
            </Form>
          </div>
        </Col>

        {/* Latest Analysis Results */}
        <Col lg={6} className="mb-4">
          {soilAnalyses.length > 0 && (
            <div className="soil-analysis-card">
              <h4 className="mb-3">
                <i className="fas fa-chart-pie me-2"></i>
                Latest Analysis Results
              </h4>
              {(() => {
                const latest = soilAnalyses[0];
                return (
                  <>
                    <div className="mb-3">
                      <h6>Fertility Score</h6>
                      <div className="d-flex align-items-center">
                        <ProgressBar
                          variant={getFertilityColor(latest.fertilityScore)}
                          now={latest.fertilityScore}
                          className="flex-grow-1 me-3"
                          style={{ height: '20px' }}
                        />
                        <Badge bg={getFertilityColor(latest.fertilityScore)} className="score-badge">
                          {latest.fertilityScore?.toFixed(1)}%
                        </Badge>
                      </div>
                      <small className="text-light">
                        {getFertilityLabel(latest.fertilityScore)}
                      </small>
                    </div>

                    <div className="mb-3">
                      <h6>Key Metrics</h6>
                      <Row>
                        <Col xs={6}>
                          <div className="mb-2">
                            <strong>pH Level:</strong> {latest.phLevel}
                          </div>
                          <div className="mb-2">
                            <strong>Soil Type:</strong> {latest.soilType}
                          </div>
                        </Col>
                        <Col xs={6}>
                          <div className="mb-2">
                            <strong>Moisture:</strong> {latest.moistureContent?.toFixed(1)}%
                          </div>
                          <div className="mb-2">
                            <strong>Organic Matter:</strong> {latest.organicMatter?.toFixed(1)}%
                          </div>
                        </Col>
                      </Row>
                    </div>

                    <div>
                      <h6>Recommendations</h6>
                      <p className="small">
                        {latest.recommendations || 'No specific recommendations available.'}
                      </p>
                    </div>
                  </>
                );
              })()}
            </div>
          )}
        </Col>
      </Row>

      {/* Charts Section */}
      {soilAnalyses.length > 0 && (
        <Row className="mb-4">
          <Col lg={8}>
            <div className="chart-container">
              <h4 className="mb-3">Nutrient Analysis</h4>
              <ResponsiveContainer width="100%" height={300}>
                <BarChart data={formatNutrientData()}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="name" />
                  <YAxis />
                  <Tooltip />
                  <Legend />
                  <Bar dataKey="value" fill="#28a745" name="Current Level (%)" />
                  <Bar dataKey="optimal" fill="#17a2b8" name="Optimal Level (%)" />
                </BarChart>
              </ResponsiveContainer>
            </div>
          </Col>
          <Col lg={4}>
            <div className="chart-container">
              <h4 className="mb-3">Soil Type Distribution</h4>
              <ResponsiveContainer width="100%" height={300}>
                <PieChart>
                  <Pie
                    data={formatSoilTypeData()}
                    cx="50%"
                    cy="50%"
                    labelLine={false}
                    label={({ name, percent }) => `${name} ${(percent * 100).toFixed(0)}%`}
                    outerRadius={80}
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
            </div>
          </Col>
        </Row>
      )}

      {/* Analysis History */}
      <Row>
        <Col>
          <div className="form-section">
            <h4 className="mb-3">Analysis History</h4>
            {loading ? (
              <div className="loading-spinner">
                <Spinner animation="border" />
              </div>
            ) : soilAnalyses.length > 0 ? (
              <div className="row">
                {soilAnalyses.map((analysis) => (
                  <div key={analysis.id} className="col-md-6 col-lg-4 mb-3">
                    <Card>
                      <Card.Body>
                        <div className="d-flex justify-content-between align-items-start mb-2">
                          <h6 className="card-title">{analysis.location}</h6>
                          <Badge bg={getFertilityColor(analysis.fertilityScore)}>
                            {analysis.fertilityScore?.toFixed(1)}%
                          </Badge>
                        </div>
                        <p className="small text-muted mb-2">
                          {new Date(analysis.analyzedDate).toLocaleDateString()}
                        </p>
                        <div className="mb-2">
                          <span className="badge bg-secondary me-2">{analysis.soilType}</span>
                          <span className="small">pH: {analysis.phLevel}</span>
                        </div>
                        <div className="small">
                          <div>N: {analysis.nitrogenContent?.toFixed(2)}%</div>
                          <div>P: {analysis.phosphorusContent?.toFixed(2)}%</div>
                          <div>K: {analysis.potassiumContent?.toFixed(2)}%</div>
                        </div>
                      </Card.Body>
                    </Card>
                  </div>
                ))}
              </div>
            ) : (
              <div className="text-center py-5">
                <i className="fas fa-flask fa-3x text-muted mb-3"></i>
                <p className="text-muted">No soil analysis records found</p>
                <p className="small text-muted">Start by creating your first soil analysis above</p>
              </div>
            )}
          </div>
        </Col>
      </Row>
    </Container>
  );
};

export default SoilAnalysis;
