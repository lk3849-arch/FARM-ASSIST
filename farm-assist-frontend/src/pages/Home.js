import React, { useState, useEffect } from 'react';
import { Container, Row, Col, Card, Button } from 'react-bootstrap';
import { Link } from 'react-router-dom';

const Home = () => {
  const [stats, setStats] = useState({
    totalCrops: 0,
    climateRecords: 0,
    soilAnalyses: 0
  });

  useEffect(() => {
    fetchStats();
  }, []);

  const fetchStats = async () => {
    try {
      // Fetch basic statistics (these endpoints would need to be implemented in the backend)
      setStats({
        totalCrops: 6,
        climateRecords: 150,
        soilAnalyses: 50
      });
    } catch (error) {
      console.error('Error fetching stats:', error);
    }
  };

  const features = [
    {
      icon: 'fas fa-cloud-sun',
      title: 'Climate Monitoring',
      description: 'Track and analyze weather patterns, temperature, humidity, and rainfall data to make informed farming decisions.',
      link: '/climate'
    },
    {
      icon: 'fas fa-microscope',
      title: 'Soil Analysis',
      description: 'Analyze soil composition, pH levels, and nutrient content to optimize crop selection and fertilizer usage.',
      link: '/soil-analysis'
    },
    {
      icon: 'fas fa-chart-line',
      title: 'Smart Dashboard',
      description: 'View comprehensive analytics and insights about your farming operations in one centralized location.',
      link: '/dashboard'
    }
  ];

  return (
    <>
      {/* Hero Section */}
      <div className="hero-section">
        <Container>
          <Row className="align-items-center">
            <Col lg={6}>
              <h1 className="display-4 fw-bold mb-4">
                Smart Farming for Better Tomorrow
              </h1>
              <p className="lead mb-4">
                Leverage advanced analytics and AI-powered insights to optimize your crop selection, 
                monitor soil health, and make data-driven farming decisions.
              </p>
              <div className="d-flex gap-3">
                <Link to="/dashboard">
                  <Button variant="light" size="lg">
                    View Dashboard
                  </Button>
                </Link>
              </div>
            </Col>
            <Col lg={6} className="text-center">
              <i className="fas fa-tractor" style={{ fontSize: '15rem', opacity: 0.8 }}></i>
            </Col>
          </Row>
        </Container>
      </div>

      {/* Statistics Section */}
      <Container className="mb-5">
        <Row>
          <Col md={4}>
            <div className="dashboard-stat">
              <h3>{stats.totalCrops}</h3>
              <p className="text-muted mb-0">Crop Varieties</p>
            </div>
          </Col>
          <Col md={4}>
            <div className="dashboard-stat">
              <h3>{stats.climateRecords}</h3>
              <p className="text-muted mb-0">Climate Records</p>
            </div>
          </Col>
          <Col md={4}>
            <div className="dashboard-stat">
              <h3>{stats.soilAnalyses}</h3>
              <p className="text-muted mb-0">Soil Analyses</p>
            </div>
          </Col>
        </Row>
      </Container>

      {/* Features Section */}
      <Container>
        <Row className="mb-5">
          <Col className="text-center">
            <h2 className="mb-3">Our Features</h2>
            <p className="lead text-muted">
              Comprehensive tools to help you make the best farming decisions
            </p>
          </Col>
        </Row>
        
        <Row>
          {features.map((feature, index) => (
            <Col md={6} lg={3} key={index} className="mb-4">
              <Card className="feature-card h-100 text-center">
                <Card.Body>
                  <div className="feature-icon">
                    <i className={feature.icon}></i>
                  </div>
                  <Card.Title>{feature.title}</Card.Title>
                  <Card.Text>
                    {feature.description}
                  </Card.Text>
                  <Link to={feature.link}>
                    <Button variant="primary" size="sm">
                      Learn More
                    </Button>
                  </Link>
                </Card.Body>
              </Card>
            </Col>
          ))}
        </Row>
      </Container>

      {/* How It Works Section */}
      <Container className="my-5">
        <Row className="mb-5">
          <Col className="text-center">
            <h2 className="mb-3">How It Works</h2>
            <p className="lead text-muted">
              Simple steps to get personalized farming recommendations
            </p>
          </Col>
        </Row>
        
        <Row>
          <Col md={4} className="text-center mb-4">
            <div className="mb-3">
              <i className="fas fa-map-marker-alt feature-icon"></i>
            </div>
            <h5>1. Enter Location</h5>
            <p className="text-muted">
              Provide your farm location to get location-specific climate data and recommendations.
            </p>
          </Col>
          <Col md={4} className="text-center mb-4">
            <div className="mb-3">
              <i className="fas fa-vial feature-icon"></i>
            </div>
            <h5>2. Analyze Soil</h5>
            <p className="text-muted">
              Input soil composition and properties to get detailed analysis and improvement suggestions.
            </p>
          </Col>
          <Col md={4} className="text-center mb-4">
            <div className="mb-3">
              <i className="fas fa-lightbulb feature-icon"></i>
            </div>
            <h5>3. Get Insights</h5>
            <p className="text-muted">
              Receive AI-powered insights and analytics to optimize your farming operations and improve yields.
            </p>
          </Col>
        </Row>
      </Container>

      {/* Call to Action */}
      <div className="bg-light py-5">
        <Container>
          <Row>
            <Col className="text-center">
              <h3 className="mb-3">Ready to Start Smart Farming?</h3>
              <p className="lead mb-4">
                Join thousands of farmers who are already using our platform to improve their yields.
              </p>
              <Link to="/dashboard">
                <Button variant="success" size="lg">
                  View Dashboard
                </Button>
              </Link>
            </Col>
          </Row>
        </Container>
      </div>
    </>
  );
};

export default Home;
