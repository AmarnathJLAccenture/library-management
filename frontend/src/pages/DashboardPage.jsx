/**
 * DashboardPage — landing page showing key library metrics at a glance.
 * Shows 4 stat cards. All show "—" until F-09 is implemented.
 * Feature: FEAT-003 (F-09)
 */
import { useEffect, useState } from 'react'
import StatCard from '../components/shared/StatCard'
import { getDashboardStats } from '../api/dashboardApi'

export default function DashboardPage() {
  const [stats, setStats] = useState(null)

  useEffect(() => {
    // TODO: [F-09] Uncomment to load real stats:
    // getDashboardStats().then(setStats).catch(console.error)
  }, [])

  return (
    <div>
      <div className="mb-6">
        <h1 className="text-2xl font-bold text-gray-900">Dashboard</h1>
        <p className="text-sm text-gray-500 mt-1">Library overview — implement F-09 to load real data</p>
      </div>

      <div className="grid grid-cols-2 gap-4 mb-8">
        <StatCard
          label="Total Books"
          value={stats?.totalBooks}
          icon="📚"
          color="indigo"
          todo="TODO: F-09"
        />
        <StatCard
          label="Total Members"
          value={stats?.totalMembers}
          icon="👤"
          color="green"
          todo="TODO: F-09"
        />
        <StatCard
          label="Active Loans"
          value={stats?.activeLoans}
          icon="📋"
          color="amber"
          todo="TODO: F-09"
        />
        <StatCard
          label="Overdue Loans"
          value={stats?.overdueLoans}
          icon="⚠️"
          color="red"
          todo="TODO: F-09"
        />
      </div>

      {/* SCDD Feature Roadmap — visible in the UI for demo purposes */}
      <div className="bg-white rounded-xl border border-gray-200 p-5">
        <h2 className="font-semibold text-gray-800 mb-3">📍 Feature Roadmap (SCDD Demo)</h2>
        <div className="space-y-1.5">
          {[
            { id: 'F-01', label: 'List all books',          done: false },
            { id: 'F-02', label: 'Get book by ID',          done: false },
            { id: 'F-03', label: 'Add a new book',          done: false },
            { id: 'F-04', label: 'Register a member',       done: false },
            { id: 'F-05', label: 'List all members',        done: false },
            { id: 'F-06', label: 'Create a loan',           done: false },
            { id: 'F-07', label: 'Return a book',           done: false },
            { id: 'F-08', label: 'List overdue loans',      done: false },
            { id: 'F-09', label: 'Dashboard stats',         done: false },
            { id: 'F-10', label: 'Search books',            done: false },
          ].map(f => (
            <div key={f.id} className="flex items-center gap-2 text-sm">
              <span className={`w-5 h-5 rounded-full flex items-center justify-center text-xs font-bold
                ${f.done ? 'bg-green-100 text-green-700' : 'bg-gray-100 text-gray-400'}`}>
                {f.done ? '✓' : '○'}
              </span>
              <span className="text-gray-500 font-mono text-xs w-10">{f.id}</span>
              <span className={f.done ? 'text-gray-700' : 'text-gray-400'}>{f.label}</span>
              {!f.done && <span className="ml-auto text-xs text-amber-500">TODO</span>}
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}
