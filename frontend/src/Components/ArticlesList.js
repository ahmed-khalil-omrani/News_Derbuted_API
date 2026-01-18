import { Article } from "./Article";

export function ArticlesList({ articles, onSelectArticle }) {
  return (
    <ul className="list list-articles">
      {articles?.map((article) => (
        <Article
          article={article}
          key={article.id}
          onSelectArticle={onSelectArticle}
        />
      ))}
    </ul>
  );
}
