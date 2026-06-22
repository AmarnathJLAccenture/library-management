import axiosInstance from './axiosInstance'

// TODO: [F-06] Implement — POST /api/loans
export const createLoan = async (data) => {
  // return axiosInstance.post('/loans', data).then(r => r.data)
}

// TODO: [F-07] Implement — PUT /api/loans/:id/return
export const returnBook = async (id) => {
  // return axiosInstance.put(`/loans/${id}/return`).then(r => r.data)
}

// TODO: [F-08] Implement — GET /api/loans/overdue
export const getOverdueLoans = async () => {
  // return axiosInstance.get('/loans/overdue').then(r => r.data)
  return []
}
