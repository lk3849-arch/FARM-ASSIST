import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Home from './pages/Home';
import Dashboard from './pages/Dashboard';
import ClimateData from './pages/ClimateData';
import SoilAnalysis from './pages/SoilAnalysis';
import Footer from './components/Footer';

function App() {
  return (
    <Router>
      <div className="App">
        <Navbar />
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/climate" element={<ClimateData />} />
          <Route path="/soil-analysis" element={<SoilAnalysis />} />
        </Routes>
        <Footer />
      </div>
    </Router>
  );
}

export default App;
