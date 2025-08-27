import React, { useEffect, useState } from 'react'
import { AppBar, Toolbar, Typography, TextField, Grid, Card, CardContent, CardActions, Button } from '@mui/material'
import api from '../lib/api'
import { useCart } from '../state/CartContext'
import { useAuth } from '../state/AuthContext'
import { Link } from 'react-router-dom'

export default function Home(){
  const [q, setQ] = useState('')
  const [books, setBooks] = useState([])
  const { add } = useCart()
  const { user, logout } = useAuth()

  useEffect(() => { load() }, [])
  const load = async () => {
    const { data } = await api.get('/books')
    setBooks(data)
  }
  const search = async (e) => {
    const { data } = await api.get('/books', { params: { q } })
    setBooks(data)
  }

  return (<>
    <AppBar position="static"><Toolbar>
      <Typography variant="h6" sx={{flex:1}}>Bookstore</Typography>
      {user ? <>
        <Typography sx={{mr:2}}>{user.username} ({user.role})</Typography>
        <Button color="inherit" component={Link} to="/cart">Cart</Button>
        {user.role==='ADMIN' && <Button color="inherit" component={Link} to="/admin/books">Admin</Button>}
        <Button color="inherit" onClick={logout}>Logout</Button>
      </> : <>
        <Button color="inherit" component={Link} to="/login">Login</Button>
        <Button color="inherit" component={Link} to="/register">Register</Button>
      </>}
    </Toolbar></AppBar>

    <div style={{display:'flex', gap:8, margin:'16px 0'}}>
      <TextField value={q} onChange={e=>setQ(e.target.value)} label="Search books" size="small"/>
      <Button variant="contained" onClick={search}>Search</Button>
    </div>

    <Grid container spacing={2}>
      {books.map(b => (
        <Grid item xs={12} sm={6} key={b.id}>
          <Card>
            <CardContent>
              <Typography variant="h6">{b.title}</Typography>
              <Typography variant="body2" color="text.secondary">{b.author?.name}</Typography>
              <Typography sx={{mt:1}}>{b.price} €</Typography>
            </CardContent>
            <CardActions>
              <Button onClick={()=>add(b,1)} variant="contained">Add to cart</Button>
            </CardActions>
          </Card>
        </Grid>
      ))}
    </Grid>
  </>)
}
