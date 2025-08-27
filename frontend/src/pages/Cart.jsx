import React from 'react'
import { useCart } from '../state/CartContext'
import { Button, Stack, Typography } from '@mui/material'
import { Link } from 'react-router-dom'

export default function Cart(){
  const { items, remove, clear } = useCart()
  const total = items.reduce((s, i) => s + i.book.price * i.quantity, 0)
  return <Stack spacing={2}>
    <Typography variant="h5">Cart</Typography>
    {items.map(i => (
      <div key={i.book.id} style={{display:'flex', justifyContent:'space-between'}}>
        <div>{i.book.title} x {i.quantity}</div>
        <div>
          <Button onClick={()=>remove(i.book.id)}>Remove</Button>
        </div>
      </div>
    ))}
    <Typography>Total: {total.toFixed(2)} €</Typography>
    <Button component={Link} to="/checkout" variant="contained">Checkout</Button>
    <Button onClick={clear}>Clear</Button>
  </Stack>
}
