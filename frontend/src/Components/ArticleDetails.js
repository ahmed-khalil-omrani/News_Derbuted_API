import { useState, useEffect } from "react";
import { Loader } from "./Loader";
import StarRating from "./StarRating";

export function ArticleDetails({
  selectedArtical,
  onCloseArticle,
  onAddWatched,
  watched,
}) {
  const [article, setArticle] = useState(selectedArtical);
  const [loading, setLoading] = useState(false);
  const [userRating, setUserRating] = useState(null);
  console.log("from comp" + article.title);
  function handleAdd() {
    const newWatchedArticle = {
      image: article.urlToImage,
      title: article.title,
      publishedAt: article.publishedAt,
      url: article.url,
      readTime: Number(article.readTime),
      starRating: Number(article.starRating),
      userRating,
    };
    onAddWatched(newWatchedArticle);
    onCloseArticle();
  }
  return (
    <div className="details">
      {loading ? (
        <Loader />
      ) : (
        <>
          <header>
            <button onClick={onCloseArticle} className="btn-back">
              &larr;
            </button>
            <img
              src={article.urlToImage}
              alt={`Image of ${article?.source?.name}`}
            />
            <div className="details-overview">
              <h2>{article.title}</h2>
              <p>✒️{article.author}</p>
              <p>🗓 {article.publishedAt}</p>
            </div>
          </header>
          <section>
            <p className="rating">
              <StarRating
                maxRating={10}
                size={38}
                onSetMovieRating={setUserRating}
              />
              {userRating > 0 && (
                <button className="btn-add" onClick={handleAdd}>
                  + Mark as read
                </button>
              )}
            </p>
            <p>
              <em>{article.description}</em>
              <br />
              <br />
              <em>{article.content}</em>
            </p>
            <a href={article.url} target="_blank" rel="noopener noreferrer">
              Read more
            </a>
          </section>
        </>
      )}
    </div>
  );
}
