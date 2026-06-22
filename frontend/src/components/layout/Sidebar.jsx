import { NavLink } from 'react-router-dom'

const links = [
  { to: '/',        label: 'Dashboard', icon: '📊' },
  { to: '/books',   label: 'Books',     icon: '📚' },
  { to: '/members', label: 'Members',   icon: '👤' },
  { to: '/loans',   label: 'Loans',     icon: '📋' },
]

export default function Sidebar() {
  return (
    <aside className="w-56 min-h-screen bg-gray-900 text-white flex flex-col">
      {/* Brand */}
      <div className="px-5 py-5 border-b border-gray-700">
        <span className="text-lg font-bold tracking-tight">📖 LibraryMS</span>
        <p className="text-xs text-gray-400 mt-0.5">SCDD Demo</p>
      </div>

      {/* Nav */}
      <nav className="flex-1 px-3 py-4 space-y-1">
        {links.map(({ to, label, icon }) => (
          <NavLink
            key={to}
            to={to}
            end={to === '/'}
            className={({ isActive }) =>
              `flex items-center gap-3 px-3 py-2.5 rounded-lg text-sm font-medium transition ${
                isActive
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-400 hover:bg-gray-800 hover:text-white'
              }`
            }
          >
            <span>{icon}</span>
            {label}
          </NavLink>
        ))}
      </nav>

      {/* Footer hint */}
      <div className="px-4 py-4 border-t border-gray-700">
        <p className="text-xs text-gray-500">Read .ai/copilot-instructions.md to start implementing features</p>
      </div>
    </aside>
  )
}
