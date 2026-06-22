/**
 * MembersPage — lists registered library members and allows registration.
 * Features: F-04 (register), F-05 (list all)
 * All features are stubbed — implement tasks in features/member-management/feature.md
 */
import { useEffect } from 'react'
import PageHeader from '../components/shared/PageHeader'
import EmptyState from '../components/shared/EmptyState'
import LoadingSpinner from '../components/shared/LoadingSpinner'
import { useMembers } from '../hooks/useMembers'

export default function MembersPage() {
  const { members, loading, error, fetchMembers } = useMembers()

  useEffect(() => {
    // TODO: [F-05] Call fetchMembers() here to load members on mount
  }, [])

  if (loading) return <LoadingSpinner />

  return (
    <div>
      <PageHeader
        title="Members"
        actionLabel="Register Member"
        onAction={() => {
          // TODO: [F-04] Open a "Register Member" modal/form
          alert('TODO: F-04 — Implement Register Member modal')
        }}
      />

      {error && (
        <div className="mb-4 p-3 bg-red-50 border border-red-200 rounded-lg text-sm text-red-700">
          {error}
        </div>
      )}

      {members.length === 0 ? (
        <EmptyState
          icon="👤"
          title="No members yet"
          message="Implement F-05 to load members, or F-04 to register the first one."
          action="Register Member"
          onAction={() => alert('TODO: F-04')}
        />
      ) : (
        // TODO: [F-05] Replace with real table once members load
        <div className="bg-white rounded-xl border border-gray-200 overflow-hidden">
          <table className="w-full text-sm">
            <thead className="bg-gray-50 border-b border-gray-200">
              <tr>
                {['Member #', 'Name', 'Email', 'Status', 'Active Loans'].map(h => (
                  <th key={h} className="px-4 py-3 text-left font-medium text-gray-600">{h}</th>
                ))}
              </tr>
            </thead>
            <tbody>
              {members.map(m => (
                <tr key={m.id} className="border-b border-gray-100 hover:bg-gray-50">
                  <td className="px-4 py-3 font-mono text-xs text-gray-500">{m.memberNumber}</td>
                  <td className="px-4 py-3 font-medium text-gray-800">{m.fullName}</td>
                  <td className="px-4 py-3 text-gray-600">{m.email}</td>
                  <td className="px-4 py-3">
                    <span className={`px-2 py-0.5 rounded-full text-xs font-medium
                      ${m.status === 'ACTIVE' ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-600'}`}>
                      {m.status}
                    </span>
                  </td>
                  <td className="px-4 py-3 text-gray-600">{m.activeLoansCount}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
