import { useState, useCallback } from 'react'
import { getAllBooks, createBook, searchBooks } from '../api/bookApi'

/**
 * useBooks — manages book list state and actions.
 * Feature: FEAT-001 (F-01, F-03, F-10)
 */
export const useBooks = () => {
  const [books, setBooks] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const fetchBooks = useCallback(async () => {
    setLoading(true)
    setError(null)
    try {
      // TODO: [F-01] Uncomment when backend is ready:
      // const data = await getAllBooks()
      // setBooks(data)
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to load books')
    } finally {
      setLoading(false)
    }
  }, [])

  const addBook = useCallback(async (data) => {
    // TODO: [F-03] Call createBook(data), then call fetchBooks() to refresh list
  }, [fetchBooks])

  const search = useCallback(async (q) => {
    // TODO: [F-10] Call searchBooks(q) and setBooks() with results
  }, [])

  return { books, loading, error, fetchBooks, addBook, search }
}
