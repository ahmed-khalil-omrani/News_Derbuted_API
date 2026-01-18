export function Article({ article, onSelectArticle }) {
  return (
    <li onClick={() => onSelectArticle(article)}>
      <img src={article.urlToImage} alt={`${article.source.name} image`} />
      <h3>{article.title}</h3>
      <div>
        <p>
          <span>✒️</span>
          <span>{article.author}</span>
        </p>
        <p>
          <span>🗓</span>
          <span>{article.publishedAt}</span>
        </p>
      </div>
      {/*  <a href={article.url} target="_blank" rel="noopener noreferrer">
        Read more
      </a> */}
    </li>
  );
}
