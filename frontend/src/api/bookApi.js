import axiosInstance from './axiosInstance'

// TODO: [F-01] Implement — GET /api/books
export const getAllBooks = async () => {
  // return axiosInstance.get('/books').then(r => r.data)
  return []
}

// TODO: [F-02] Implement — GET /api/books/:id
export const getBookById = async (id) => {
  // return axiosInstance.get(`/books/${id}`).then(r => r.data)
  return null
}

// TODO: [F-03] Implement — POST /api/books
export const createBook = async (data) => {
  // return axiosInstance.post('/books', data).then(r => r.data)
}

// TODO: [F-10] Implement — GET /api/books/search?q=
export const searchBooks = async (q) => {
  // return axiosInstance.get('/books/search', { params: { q } }).then(r => r.data)
  return []
}
