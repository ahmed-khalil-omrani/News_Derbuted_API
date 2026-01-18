import { average } from "../App";

export function Summary({ watched }) {
  const avgStarRating = average(
    watched.map((article) => article.starRating || 0)
  );
  const avgUserRating = average(
    watched.map((article) => article.userRating || 0)
  );
  const avgReadTime = average(watched.map((article) => article.readTime || 0));
  return (
    <div className="summary">
      <h2>Articles you read</h2>
      <div>
        <p>
          <span>#️⃣</span>
          <span>{watched.length} articles</span>
        </p>

        <p>
          <span>🌟</span>
          <span>{avgUserRating}</span>
        </p>
      </div>
    </div>
  );
}
