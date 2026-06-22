import { Link } from 'react-router-dom'

export default function NotFoundPage() {
  return (
    <div className="min-h-screen flex flex-col items-center justify-center bg-gray-50">
      <p className="text-6xl mb-4">📭</p>
      <h1 className="text-3xl font-bold text-gray-800 mb-2">404 — Page Not Found</h1>
      <p className="text-gray-500 mb-6">That page doesn't exist in LibraryMS.</p>
      <Link to="/" className="px-5 py-2 bg-indigo-600 text-white rounded-lg hover:bg-indigo-700 transition">
        Back to Dashboard
      </Link>
    </div>
  )
}
