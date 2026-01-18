export function WatchedArticle({ article }) {
  return (
    <li>
      <img src={article.image} alt={`${article.title} image`} />
      <h3>{article.title}</h3>
      <div>
        <p>
          <span>🌟</span>
          <span>{article.userRating}</span>
        </p>
        <a href={article.url} target="_blank" rel="noopener noreferrer">
          Read more
        </a>
      </div>
    </li>
  );
}
