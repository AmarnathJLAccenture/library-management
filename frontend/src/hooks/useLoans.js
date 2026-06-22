import { useState, useCallback } from 'react'
import { createLoan, returnBook, getOverdueLoans } from '../api/loanApi'

/**
 * useLoans — manages loan actions and overdue list.
 * Feature: FEAT-003 (F-06, F-07, F-08)
 */
export const useLoans = () => {
  const [overdueLoans, setOverdueLoans] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const fetchOverdueLoans = useCallback(async () => {
    setLoading(true)
    setError(null)
    try {
      // TODO: [F-08] Uncomment when backend is ready:
      // const data = await getOverdueLoans()
      // setOverdueLoans(data)
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to load overdue loans')
    } finally {
      setLoading(false)
    }
  }, [])

  const checkoutBook = useCallback(async (memberId, bookId) => {
    // TODO: [F-06] Call createLoan({ memberId, bookId }) and return the result
  }, [])

  const processReturn = useCallback(async (loanId) => {
    // TODO: [F-07] Call returnBook(loanId), then fetchOverdueLoans() to refresh
  }, [fetchOverdueLoans])

  return { overdueLoans, loading, error, fetchOverdueLoans, checkoutBook, processReturn }
}
