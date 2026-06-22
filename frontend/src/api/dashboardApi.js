import axiosInstance from './axiosInstance'

// TODO: [F-09] Implement — GET /api/dashboard/stats
export const getDashboardStats = async () => {
  // return axiosInstance.get('/dashboard/stats').then(r => r.data)
  return { totalBooks: 0, totalMembers: 0, activeLoans: 0, overdueLoans: 0 }
}
