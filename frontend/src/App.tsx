
import { BrowserRouter, Routes, Route, Link, useNavigate } from 'react-router-dom';
import Home from './pages/Home.tsx'
import Signup from './pages/Signup.tsx'
import Login from './pages/Login.tsx'
import Dashboard from "./pages/Dashboard.tsx";


function App() {
  return (
      <BrowserRouter>

        <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/signup" element={<Signup/>} />
            <Route path="/login" element={<Login/>} />
            <Route path = "/dashboard"  element={<Dashboard/>} />
        </Routes>
      </BrowserRouter>
  );
}

export default App;