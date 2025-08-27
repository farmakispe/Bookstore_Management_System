import React from 'react'
import { useCart } from '../state/CartContext'
import api from '../lib/api'
import { Button, Typography } from '@mui/material'
import { useNavigate } from 'react-router-dom'

export default function Checkout(){
  const { items, clear } = useCart()
  const nav = useNavigate()
  const submit = async () => {
    const payload = { items: items.map(i => ({ bookId: i.book.id, quantity: i.quantity })) }
    await api.post('/orders', payload)
    clear()
    nav('/')
  }
  return <div>
    <Typography variant="h5">Checkout</Typography>
    <Button variant="contained" onClick={submit}>Place order</Button>
  </div>
}
