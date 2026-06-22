/**
 * PageHeader — consistent title bar used by every page.
 * Shows a title and an optional primary action button.
 */
export default function PageHeader({ title, actionLabel, onAction }) {
  return (
    <div className="flex items-center justify-between mb-6">
      <h1 className="text-2xl font-bold text-gray-900">{title}</h1>
      {actionLabel && (
        <button
          onClick={onAction}
          className="px-4 py-2 bg-indigo-600 text-white text-sm font-medium rounded-lg hover:bg-indigo-700 transition"
        >
          + {actionLabel}
        </button>
      )}
    </div>
  )
}
