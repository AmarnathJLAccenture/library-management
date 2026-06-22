import { Outlet, useLocation } from 'react-router-dom'
import Sidebar from './Sidebar'

const pageTitles = {
  '/':        'Dashboard',
  '/books':   'Books',
  '/members': 'Members',
  '/loans':   'Loans',
}

export default function AppLayout() {
  const { pathname } = useLocation()
  const title = pageTitles[pathname] ?? 'LibraryMS'

  return (
    <div className="flex min-h-screen">
      <Sidebar />

      <div className="flex-1 flex flex-col">
        {/* Top bar */}
        <header className="h-14 bg-white border-b border-gray-200 flex items-center px-6">
          <span className="font-semibold text-gray-700">{title}</span>
          <span className="ml-auto text-xs text-gray-400 bg-amber-50 border border-amber-200 text-amber-600 px-2 py-1 rounded-full">
            🚧 Features pending — see .ai/feature-index.md
          </span>
        </header>

        {/* Page content */}
        <main className="flex-1 p-6 overflow-auto">
          <Outlet />
        </main>
      </div>
    </div>
  )
}
