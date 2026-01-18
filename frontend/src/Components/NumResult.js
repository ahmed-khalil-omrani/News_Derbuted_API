export function NumResult({ articles }) {
  return (
    <p className="num-results">
      Found <strong>{articles.length}</strong> results
    </p>
  );
}
