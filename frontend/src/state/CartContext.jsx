import React, { createContext, useContext, useState } from 'react'
const Ctx = createContext(null)
export function CartProvider({children}){
  const [items, setItems] = useState([])
  const add = (book, quantity=1) => {
    setItems(prev => {
      const i = prev.find(p => p.book.id === book.id)
      if (i) return prev.map(p => p.book.id === book.id ? {...p, quantity: p.quantity + quantity} : p)
      return [...prev, { book, quantity }]
    })
  }
  const remove = (id) => setItems(prev => prev.filter(p => p.book.id !== id))
  const clear = () => setItems([])
  return <Ctx.Provider value={{items, add, remove, clear}}>{children}</Ctx.Provider>
}
export const useCart = () => useContext(Ctx)
