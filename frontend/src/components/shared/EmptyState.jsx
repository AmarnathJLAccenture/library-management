/**
 * EmptyState — shown when a page has no data yet or a feature is not implemented.
 */
export default function EmptyState({ icon = '📭', title, message, action, onAction }) {
  return (
    <div className="flex flex-col items-center justify-center py-24 text-center">
      <div className="text-5xl mb-4">{icon}</div>
      <h3 className="text-lg font-semibold text-gray-700 mb-1">{title}</h3>
      <p className="text-sm text-gray-500 max-w-xs">{message}</p>
      {action && (
        <button
          onClick={onAction}
          className="mt-5 px-4 py-2 bg-indigo-600 text-white text-sm rounded-lg hover:bg-indigo-700 transition"
        >
          {action}
        </button>
      )}
    </div>
  )
}
