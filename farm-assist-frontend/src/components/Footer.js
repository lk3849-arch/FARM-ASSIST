import React from 'react';
import { Container, Row, Col } from 'react-bootstrap';

const Footer = () => {
  return (
    <footer className="bg-dark text-light py-4 mt-5">
      <Container>
        <Row>
          <Col md={6}>
            <h5>
              <i className="fas fa-seedling me-2"></i>
              Farm Assist
            </h5>
            <p className="mb-2">Smart farming solutions for better agriculture</p>
            <p className="small text-muted">
              Empowering farmers with data-driven insights for optimal crop selection and soil management.
            </p>
          </Col>
          <Col md={3}>
            <h6>Quick Links</h6>
            <ul className="list-unstyled">
              <li><a href="/" className="text-light text-decoration-none">Home</a></li>
              <li><a href="/dashboard" className="text-light text-decoration-none">Dashboard</a></li>
              <li><a href="/climate" className="text-light text-decoration-none">Climate Data</a></li>
              <li><a href="/soil-analysis" className="text-light text-decoration-none">Soil Analysis</a></li>
            </ul>
          </Col>
          <Col md={3}>
            <h6>Contact Info</h6>
            <p className="small mb-1">
              <i className="fas fa-envelope me-2"></i>
              info@farmassist.com
            </p>
            <p className="small mb-1">
              <i className="fas fa-phone me-2"></i>
              +91 123 456 7890
            </p>
            <div className="mt-3">
              <a href="#" className="text-light me-3"><i className="fab fa-facebook"></i></a>
              <a href="#" className="text-light me-3"><i className="fab fa-twitter"></i></a>
              <a href="#" className="text-light me-3"><i className="fab fa-instagram"></i></a>
              <a href="#" className="text-light"><i className="fab fa-linkedin"></i></a>
            </div>
          </Col>
        </Row>
        <hr className="my-3" />
        <Row>
          <Col className="text-center">
            <p className="small mb-0">
              &copy; 2025 Farm Assist. All rights reserved. | Built with Java Spring Boot & React
            </p>
          </Col>
        </Row>
      </Container>
    </footer>
  );
};

export default Footer;
