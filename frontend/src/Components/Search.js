export function Search({ query, setQuery }) {
  return (
    <input
      className="search"
      type="text"
      placeholder="Search articles..."
      value={query}
      onChange={(e) => setQuery(e.target.value)}
    />
  );
}
