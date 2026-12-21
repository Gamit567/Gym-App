
import { BrowserRouter, Routes, Route, Link, useNavigate } from 'react-router-dom';
import Home from './pages/Home.tsx'
import Signup from './pages/Signup.tsx'
import Login from './pages/Login.tsx'



function App() {
  return (
      <BrowserRouter>

        <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/signup" element={<Signup/>} />
            <Route path="/login" element={<Login/>} />
        </Routes>
      </BrowserRouter>
  );
}

export default App;