/**
 * LoansPage — shows overdue loans and allows checkout/return actions.
 * Features: F-06 (checkout), F-07 (return), F-08 (overdue list)
 * All features are stubbed — implement tasks in features/loan-management/feature.md
 */
import { useEffect } from 'react'
import PageHeader from '../components/shared/PageHeader'
import EmptyState from '../components/shared/EmptyState'
import LoadingSpinner from '../components/shared/LoadingSpinner'
import { useLoans } from '../hooks/useLoans'

export default function LoansPage() {
  const { overdueLoans, loading, error, fetchOverdueLoans, processReturn } = useLoans()

  useEffect(() => {
    // TODO: [F-08] Call fetchOverdueLoans() on mount
  }, [])

  if (loading) return <LoadingSpinner />

  return (
    <div>
      <PageHeader
        title="Loans"
        actionLabel="Check Out Book"
        onAction={() => {
          // TODO: [F-06] Open checkout form (pick member + book)
          alert('TODO: F-06 — Implement checkout form')
        }}
      />

      <h2 className="text-sm font-semibold text-red-600 uppercase tracking-wider mb-3">
        ⚠️ Overdue Loans
      </h2>

      {error && (
        <div className="mb-4 p-3 bg-red-50 border border-red-200 rounded-lg text-sm text-red-700">
          {error}
        </div>
      )}

      {overdueLoans.length === 0 ? (
        <EmptyState
          icon="📋"
          title="No overdue loans"
          message="Implement F-08 to load overdue loans from the API."
        />
      ) : (
        // TODO: [F-08] Table renders once overdueLoans is populated
        <div className="bg-white rounded-xl border border-gray-200 overflow-hidden">
          <table className="w-full text-sm">
            <thead className="bg-red-50 border-b border-red-100">
              <tr>
                {['Member', 'Book', 'Due Date', 'Days Overdue', 'Action'].map(h => (
                  <th key={h} className="px-4 py-3 text-left font-medium text-red-700">{h}</th>
                ))}
              </tr>
            </thead>
            <tbody>
              {overdueLoans.map(loan => (
                <tr key={loan.id} className="border-b border-gray-100 hover:bg-gray-50">
                  <td className="px-4 py-3 font-medium text-gray-800">{loan.memberName}</td>
                  <td className="px-4 py-3 text-gray-600">{loan.bookTitle}</td>
                  <td className="px-4 py-3 text-red-500">{loan.dueDate}</td>
                  <td className="px-4 py-3">
                    <span className="px-2 py-0.5 rounded-full text-xs font-medium bg-red-100 text-red-700">
                      {loan.daysOverdue}d overdue
                    </span>
                  </td>
                  <td className="px-4 py-3">
                    <button
                      onClick={() => processReturn(loan.id)}
                      className="px-3 py-1 text-xs bg-gray-800 text-white rounded hover:bg-gray-900 transition"
                    >
                      {/* TODO: [F-07] Wire processReturn to backend */}
                      Return
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
