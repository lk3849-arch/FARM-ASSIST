import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Form, Button, Alert, Spinner, Badge, Modal } from 'react-bootstrap';
import axios from 'axios';

const CropRecommendations = () => {
  const [recommendations, setRecommendations] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [showModal, setShowModal] = useState(false);
  const [selectedCrop, setSelectedCrop] = useState(null);
  const [formData, setFormData] = useState({
    farmerId: 1, // Default farmer ID for demo
    location: '',
    season: 'SUMMER',
    soilType: '',
    currentTemperature: '',
    currentHumidity: '',
    currentRainfall: '',
    includePreviousYearData: true
  });

  const seasons = ['SPRING', 'SUMMER', 'MONSOON', 'AUTUMN', 'WINTER'];
  const soilTypes = ['CLAY', 'SANDY', 'LOAMY', 'SILT', 'PEAT', 'CHALK'];

  useEffect(() => {
    // Load any existing recommendations for the farmer
    fetchFarmerRecommendations();
  }, []);

  const fetchFarmerRecommendations = async () => {
    try {
      const response = await axios.get(`/api/recommendations/farmer/${formData.farmerId}`);
      if (response.data.length > 0) {
        setRecommendations(response.data);
      }
    } catch (error) {
      console.error('Error fetching farmer recommendations:', error);
    }
  };

  const handleInputChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      const response = await axios.post('/api/recommendations/generate', formData);
      setRecommendations(response.data);
      setSuccess(`Generated ${response.data.length} crop recommendations!`);
      setError('');
    } catch (error) {
      setError('Failed to generate crop recommendations');
      setSuccess('');
      console.error('Error generating recommendations:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleQuickRecommendation = async () => {
    if (!formData.location || !formData.season) {
      setError('Please provide at least location and season for quick recommendations');
      return;
    }

    setLoading(true);
    try {
      const params = new URLSearchParams({
        location: formData.location,
        season: formData.season,
        ...(formData.soilType && { soilType: formData.soilType }),
        ...(formData.currentTemperature && { temperature: formData.currentTemperature }),
        ...(formData.currentHumidity && { humidity: formData.currentHumidity }),
        ...(formData.currentRainfall && { rainfall: formData.currentRainfall })
      });

      const response = await axios.post(`/api/recommendations/quick?${params}`);
      setRecommendations(response.data);
      setSuccess(`Generated ${response.data.length} quick recommendations!`);
      setError('');
    } catch (error) {
      setError('Failed to generate quick recommendations');
      setSuccess('');
      console.error('Error generating quick recommendations:', error);
    } finally {
      setLoading(false);
    }
  };

  const getScoreColor = (score) => {
    if (score >= 80) return 'success';
    if (score >= 60) return 'warning';
    return 'danger';
  };

  const getScoreLabel = (score) => {
    if (score >= 80) return 'Excellent';
    if (score >= 60) return 'Good';
    if (score >= 40) return 'Fair';
    return 'Poor';
  };

  const getRiskColor = (risk) => {
    if (risk.includes('LOW')) return 'success';
    if (risk.includes('MEDIUM')) return 'warning';
    return 'danger';
  };

  const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric'
    });
  };

  const showCropDetails = (crop) => {
    setSelectedCrop(crop);
    setShowModal(true);
  };

  return (
    <Container className="py-4">
      <Row className="mb-4">
        <Col>
          <h2>
            <i className="fas fa-seedling me-2"></i>
            Crop Recommendations
          </h2>
          <p className="text-muted">Get AI-powered crop suggestions based on your location, soil, and climate conditions</p>
        </Col>
      </Row>

      {error && <Alert variant="danger">{error}</Alert>}
      {success && <Alert variant="success">{success}</Alert>}

      <Row>
        {/* Recommendation Form */}
        <Col lg={4} className="mb-4">
          <div className="form-section">
            <h4 className="mb-3">
              <i className="fas fa-search me-2"></i>
              Get Recommendations
            </h4>
            <Form onSubmit={handleSubmit}>
              <Form.Group className="mb-3">
                <Form.Label>Location *</Form.Label>
                <Form.Control
                  type="text"
                  name="location"
                  value={formData.location}
                  onChange={handleInputChange}
                  required
                  placeholder="Enter your farm location"
                />
              </Form.Group>

              <Form.Group className="mb-3">
                <Form.Label>Season *</Form.Label>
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

              <Form.Group className="mb-3">
                <Form.Label>Soil Type</Form.Label>
                <Form.Select
                  name="soilType"
                  value={formData.soilType}
                  onChange={handleInputChange}
                >
                  <option value="">Select soil type (optional)</option>
                  {soilTypes.map(type => (
                    <option key={type} value={type}>{type}</option>
                  ))}
                </Form.Select>
              </Form.Group>

              <Row>
                <Col>
                  <Form.Group className="mb-3">
                    <Form.Label>Temperature (°C)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="currentTemperature"
                      value={formData.currentTemperature}
                      onChange={handleInputChange}
                      placeholder="Current temp"
                    />
                  </Form.Group>
                </Col>
                <Col>
                  <Form.Group className="mb-3">
                    <Form.Label>Humidity (%)</Form.Label>
                    <Form.Control
                      type="number"
                      step="0.1"
                      name="currentHumidity"
                      value={formData.currentHumidity}
                      onChange={handleInputChange}
                      placeholder="Current humidity"
                      min="0"
                      max="100"
                    />
                  </Form.Group>
                </Col>
              </Row>

              <Form.Group className="mb-3">
                <Form.Label>Rainfall (mm)</Form.Label>
                <Form.Control
                  type="number"
                  step="0.1"
                  name="currentRainfall"
                  value={formData.currentRainfall}
                  onChange={handleInputChange}
                  placeholder="Current rainfall"
                  min="0"
                />
              </Form.Group>

              <Form.Group className="mb-3">
                <Form.Check
                  type="checkbox"
                  name="includePreviousYearData"
                  checked={formData.includePreviousYearData}
                  onChange={handleInputChange}
                  label="Include previous year data"
                />
              </Form.Group>

              <div className="d-grid gap-2">
                <Button type="submit" variant="primary" disabled={loading}>
                  {loading ? (
                    <>
                      <Spinner animation="border" size="sm" className="me-2" />
                      Generating...
                    </>
                  ) : (
                    <>
                      <i className="fas fa-magic me-2"></i>
                      Get Detailed Recommendations
                    </>
                  )}
                </Button>
                
                <Button 
                  variant="outline-primary" 
                  onClick={handleQuickRecommendation}
                  disabled={loading}
                >
                  <i className="fas fa-bolt me-2"></i>
                  Quick Recommendations
                </Button>
              </div>
            </Form>
          </div>
        </Col>

        {/* Recommendations Results */}
        <Col lg={8}>
          <div className="form-section">
            <h4 className="mb-3">
              <i className="fas fa-list me-2"></i>
              Recommended Crops
              {recommendations.length > 0 && (
                <span className="text-muted ms-2">({recommendations.length} found)</span>
              )}
            </h4>

            {loading ? (
              <div className="loading-spinner">
                <Spinner animation="border" />
                <div className="mt-2">Analyzing conditions and generating recommendations...</div>
              </div>
            ) : recommendations.length > 0 ? (
              <div className="crop-grid">
                {recommendations.map((recommendation, index) => (
                  <Card key={index} className="crop-card">
                    <Card.Body>
                      <div className="d-flex justify-content-between align-items-start mb-3">
                        <h5 className="card-title mb-0">{recommendation.crop.name}</h5>
                        <Badge 
                          bg={getScoreColor(recommendation.recommendationScore)} 
                          className="score-badge"
                        >
                          {recommendation.recommendationScore?.toFixed(1)}%
                        </Badge>
                      </div>

                      <p className="text-muted small mb-3">
                        {recommendation.crop.description}
                      </p>

                      <div className="mb-3">
                        <Row className="small">
                          <Col xs={6}>
                            <div className="mb-1">
                              <strong>Climate Match:</strong> {recommendation.climateCompatibility?.toFixed(1)}%
                            </div>
                            <div className="mb-1">
                              <strong>Soil Match:</strong> {recommendation.soilCompatibility?.toFixed(1)}%
                            </div>
                          </Col>
                          <Col xs={6}>
                            <div className="mb-1">
                              <strong>Market Potential:</strong> {recommendation.marketPotential?.toFixed(1)}%
                            </div>
                            <div className="mb-1">
                              <strong>Expected Yield:</strong> {recommendation.expectedYield?.toFixed(0)} kg/ha
                            </div>
                          </Col>
                        </Row>
                      </div>

                      {recommendation.recommendedPlantingDate && (
                        <div className="mb-3">
                          <div className="small">
                            <strong>Planting:</strong> {formatDate(recommendation.recommendedPlantingDate)}
                          </div>
                          {recommendation.expectedHarvestDate && (
                            <div className="small">
                              <strong>Harvest:</strong> {formatDate(recommendation.expectedHarvestDate)}
                            </div>
                          )}
                        </div>
                      )}

                      {recommendation.riskAssessment && (
                        <div className="mb-3">
                          <Badge bg={getRiskColor(recommendation.riskAssessment)} className="w-100">
                            {recommendation.riskAssessment}
                          </Badge>
                        </div>
                      )}

                      {recommendation.expectedProfit && (
                        <div className="mb-3">
                          <strong className="text-success">
                            Expected Profit: ₹{recommendation.expectedProfit?.toFixed(0)}/ha
                          </strong>
                        </div>
                      )}

                      <div className="d-grid">
                        <Button 
                          variant="outline-primary" 
                          size="sm"
                          onClick={() => showCropDetails(recommendation)}
                        >
                          <i className="fas fa-info-circle me-2"></i>
                          View Details
                        </Button>
                      </div>
                    </Card.Body>
                  </Card>
                ))}
              </div>
            ) : (
              <div className="text-center py-5">
                <i className="fas fa-search fa-3x text-muted mb-3"></i>
                <h5 className="text-muted">No Recommendations Yet</h5>
                <p className="text-muted">
                  Fill in the form on the left to get personalized crop recommendations
                </p>
              </div>
            )}
          </div>
        </Col>
      </Row>

      {/* Crop Details Modal */}
      <Modal show={showModal} onHide={() => setShowModal(false)} size="lg">
        <Modal.Header closeButton>
          <Modal.Title>
            <i className="fas fa-seedling me-2"></i>
            {selectedCrop?.crop.name} - Detailed Information
          </Modal.Title>
        </Modal.Header>
        <Modal.Body>
          {selectedCrop && (
            <>
              <Row className="mb-4">
                <Col md={6}>
                  <h6>Recommendation Score</h6>
                  <div className="d-flex align-items-center mb-3">
                    <div className="flex-grow-1 me-3">
                      <div className="progress" style={{ height: '25px' }}>
                        <div 
                          className={`progress-bar bg-${getScoreColor(selectedCrop.recommendationScore)}`}
                          style={{ width: `${selectedCrop.recommendationScore}%` }}
                        >
                          {selectedCrop.recommendationScore?.toFixed(1)}%
                        </div>
                      </div>
                    </div>
                    <Badge bg={getScoreColor(selectedCrop.recommendationScore)}>
                      {getScoreLabel(selectedCrop.recommendationScore)}
                    </Badge>
                  </div>
                </Col>
                <Col md={6}>
                  <h6>Growth Duration</h6>
                  <p className="h5 text-primary">{selectedCrop.crop.growthDurationDays} days</p>
                </Col>
              </Row>

              <Row className="mb-4">
                <Col md={4}>
                  <h6>Climate Requirements</h6>
                  <ul className="list-unstyled small">
                    <li><strong>Temperature:</strong> {selectedCrop.crop.minTemperature}°C - {selectedCrop.crop.maxTemperature}°C</li>
                    <li><strong>Humidity:</strong> {selectedCrop.crop.minHumidity}% - {selectedCrop.crop.maxHumidity}%</li>
                    <li><strong>Rainfall:</strong> {selectedCrop.crop.minRainfall}mm - {selectedCrop.crop.maxRainfall}mm</li>
                  </ul>
                </Col>
                <Col md={4}>
                  <h6>Compatibility Scores</h6>
                  <ul className="list-unstyled small">
                    <li><strong>Climate:</strong> {selectedCrop.climateCompatibility?.toFixed(1)}%</li>
                    <li><strong>Soil:</strong> {selectedCrop.soilCompatibility?.toFixed(1)}%</li>
                    <li><strong>Market:</strong> {selectedCrop.marketPotential?.toFixed(1)}%</li>
                  </ul>
                </Col>
                <Col md={4}>
                  <h6>Expected Returns</h6>
                  <ul className="list-unstyled small">
                    <li><strong>Yield:</strong> {selectedCrop.expectedYield?.toFixed(0)} kg/ha</li>
                    <li><strong>Market Price:</strong> ₹{selectedCrop.crop.marketPrice}/kg</li>
                    <li><strong>Profit:</strong> ₹{selectedCrop.expectedProfit?.toFixed(0)}/ha</li>
                  </ul>
                </Col>
              </Row>

              {selectedCrop.reasoning && (
                <div className="mb-4">
                  <h6>Why This Crop?</h6>
                  <p className="text-muted">{selectedCrop.reasoning}</p>
                </div>
              )}

              {selectedCrop.cultivationTips && (
                <div className="mb-4">
                  <h6>Cultivation Tips</h6>
                  <p className="text-muted">{selectedCrop.cultivationTips}</p>
                </div>
              )}

              <div className="mb-4">
                <h6>Planting Schedule</h6>
                <Row>
                  <Col md={6}>
                    <p className="mb-1"><strong>Recommended Planting:</strong></p>
                    <p className="text-primary">{formatDate(selectedCrop.recommendedPlantingDate)}</p>
                  </Col>
                  <Col md={6}>
                    <p className="mb-1"><strong>Expected Harvest:</strong></p>
                    <p className="text-success">{formatDate(selectedCrop.expectedHarvestDate)}</p>
                  </Col>
                </Row>
              </div>

              {selectedCrop.riskAssessment && (
                <div>
                  <h6>Risk Assessment</h6>
                  <Badge bg={getRiskColor(selectedCrop.riskAssessment)} className="p-2">
                    {selectedCrop.riskAssessment}
                  </Badge>
                </div>
              )}
            </>
          )}
        </Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={() => setShowModal(false)}>
            Close
          </Button>
        </Modal.Footer>
      </Modal>
    </Container>
  );
};

export default CropRecommendations;
