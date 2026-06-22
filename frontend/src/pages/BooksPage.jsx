/**
 * BooksPage — displays and manages the library book catalog.
 * Features: F-01 (list), F-02 (detail), F-03 (add), F-10 (search)
 * All features are stubbed — implement tasks in features/book-management/feature.md
 */
import { useEffect } from 'react'
import PageHeader from '../components/shared/PageHeader'
import EmptyState from '../components/shared/EmptyState'
import LoadingSpinner from '../components/shared/LoadingSpinner'
import { useBooks } from '../hooks/useBooks'

export default function BooksPage() {
  const { books, loading, error, fetchBooks, addBook } = useBooks()

  useEffect(() => {
    // TODO: [F-01] Call fetchBooks() here to load books on mount
  }, [])

  if (loading) return <LoadingSpinner />

  return (
    <div>
      <PageHeader
        title="Books"
        actionLabel="Add Book"
        onAction={() => {
          // TODO: [F-03] Open an "Add Book" modal/form
          alert('TODO: F-03 — Implement Add Book modal')
        }}
      />

      {/* TODO: [F-10] Add a search input here that calls search(query) from useBooks */}

      {error && (
        <div className="mb-4 p-3 bg-red-50 border border-red-200 rounded-lg text-sm text-red-700">
          {error}
        </div>
      )}

      {books.length === 0 ? (
        <EmptyState
          icon="📚"
          title="No books yet"
          message="Implement F-01 to load books, or F-03 to add the first one."
          action="Add First Book"
          onAction={() => alert('TODO: F-03')}
        />
      ) : (
        // TODO: [F-01] Replace this with a real table once books load
        <div className="bg-white rounded-xl border border-gray-200 overflow-hidden">
          <table className="w-full text-sm">
            <thead className="bg-gray-50 border-b border-gray-200">
              <tr>
                {['Title', 'Author', 'ISBN', 'Available', 'Total'].map(h => (
                  <th key={h} className="px-4 py-3 text-left font-medium text-gray-600">{h}</th>
                ))}
              </tr>
            </thead>
            <tbody>
              {books.map(book => (
                <tr key={book.id} className="border-b border-gray-100 hover:bg-gray-50">
                  <td className="px-4 py-3 font-medium text-gray-800">{book.title}</td>
                  <td className="px-4 py-3 text-gray-600">{book.author}</td>
                  <td className="px-4 py-3 text-gray-500 font-mono text-xs">{book.isbn}</td>
                  <td className="px-4 py-3">
                    <span className={`px-2 py-0.5 rounded-full text-xs font-medium
                      ${book.availableCopies > 0 ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-600'}`}>
                      {book.availableCopies}
                    </span>
                  </td>
                  <td className="px-4 py-3 text-gray-500">{book.totalCopies}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
