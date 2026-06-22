/**
 * StatCard — dashboard summary card showing a metric with an icon.
 * Shows "—" when value is null/undefined (feature not yet implemented).
 */
export default function StatCard({ label, value, icon, color = 'indigo', todo }) {
  const colors = {
    indigo: 'bg-indigo-50 text-indigo-600',
    green:  'bg-green-50  text-green-600',
    amber:  'bg-amber-50  text-amber-600',
    red:    'bg-red-50    text-red-600',
  }

  return (
    <div className="bg-white rounded-xl border border-gray-200 p-5 flex items-center gap-4">
      <div className={`w-12 h-12 rounded-lg flex items-center justify-center text-xl ${colors[color]}`}>
        {icon}
      </div>
      <div>
        <p className="text-sm text-gray-500">{label}</p>
        <p className="text-2xl font-bold text-gray-900">
          {value !== null && value !== undefined ? value : '—'}
        </p>
        {todo && <p className="text-xs text-amber-500 mt-0.5">{todo}</p>}
      </div>
    </div>
  )
}
