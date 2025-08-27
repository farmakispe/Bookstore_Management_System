import React from 'react'
import ReactDOM from 'react-dom/client'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { CssBaseline, Container } from '@mui/material'
import Home from './pages/Home.jsx'
import Login from './pages/Login.jsx'
import Register from './pages/Register.jsx'
import Cart from './pages/Cart.jsx'
import Checkout from './pages/Checkout.jsx'
import AdminBooks from './pages/AdminBooks.jsx'
import { AuthProvider, useAuth } from './state/AuthContext.jsx'
import { CartProvider } from './state/CartContext.jsx'

function Protected({ children, admin }){
  const { user } = useAuth();
  if (!user) return <Navigate to="/login" replace />;
  if (admin && user.role !== 'ADMIN') return <Navigate to="/" replace />;
  return children;
}

function App(){
  return (
    <AuthProvider>
      <CartProvider>
        <CssBaseline />
        <BrowserRouter>
          <Container maxWidth="md" sx={{pt:4}}>
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/login" element={<Login />} />
              <Route path="/register" element={<Register />} />
              <Route path="/cart" element={<Cart />} />
              <Route path="/checkout" element={<Protected><Checkout /></Protected>} />
              <Route path="/admin/books" element={<Protected admin><AdminBooks /></Protected>} />
            </Routes>
          </Container>
        </BrowserRouter>
      </CartProvider>
    </AuthProvider>
  )
}

ReactDOM.createRoot(document.getElementById('root')).render(<App />)
