import { WatchedArticle } from "./WatchedArticle";

export function WatchedArticles({ watched }) {
  return (
    <ul className="list">
      {watched.map((article) => (
        <WatchedArticle article={article} key={article.id} />
      ))}
    </ul>
  );
}
