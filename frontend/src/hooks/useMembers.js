import { useState, useCallback } from 'react'
import { getAllMembers, registerMember } from '../api/memberApi'

/**
 * useMembers — manages member list state and actions.
 * Feature: FEAT-002 (F-04, F-05)
 */
export const useMembers = () => {
  const [members, setMembers] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const fetchMembers = useCallback(async () => {
    setLoading(true)
    setError(null)
    try {
      // TODO: [F-05] Uncomment when backend is ready:
      // const data = await getAllMembers()
      // setMembers(data)
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to load members')
    } finally {
      setLoading(false)
    }
  }, [])

  const addMember = useCallback(async (data) => {
    // TODO: [F-04] Call registerMember(data), then fetchMembers() to refresh list
  }, [fetchMembers])

  return { members, loading, error, fetchMembers, addMember }
}
