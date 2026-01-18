import { use, useEffect, useRef, useState } from "react";
import { Loader } from "./Components/Loader";
import { ErrorMessage } from "./Components/ErrorMessage";
import { Main } from "./Components/Main";
import { Logo } from "./Components/Logo";
import { Search } from "./Components/Search";
import { NumResult } from "./Components/NumResult";
import { NavBar } from "./Components/NavBar";
import { Box } from "./Components/Box";
import { ArticlesList } from "./Components/ArticlesList";
import { Summary } from "./Components/Summary";
import { WatchedArticles } from "./Components/WatchedArticles";
import { ArticleDetails } from "./Components/ArticleDetails";
import LanguageSelector from "./Components/LanguageSelector";

export const average = (arr) =>
  arr.reduce((acc, cur, i, arr) => acc + cur / arr.length, 0);

export default function App() {
  const [query, setQuery] = useState("");
  const [articles, setArticles] = useState([]);
  const [watched, setWatched] = useState([]);
  const [loading, setLoading] = useState(false);
  const [loading2, setLoading2] = useState(false);
  const [error, setError] = useState("");
  const [error2, setError2] = useState("");
  const [selectedArtical, setselectedArtical] = useState(null);
  const [selectedLanguage, setSelectedLanguage] = useState("");
  const [details, setDetails] = useState(false);
  const socketRef = useRef(null);

  useEffect(function () {
    async function fetchArticles() {
      try {
        socketRef.current = new WebSocket(`ws://localhost:8080/ws/news`);
        socketRef.current.onopen = () => {
          console.log("connected");
        };
        socketRef.current.onmessage = (event) => {
          const data = JSON.parse(event.data);
          console.log(data);
          setArticles(Array.isArray(data) ? data : data.article || []);
        };

        socketRef.current.onerror = (err) => {
          setError(err);
        };
        socketRef.current.onclose = () => {
          console.log("Socket closed");
        };
        return () => {
          if (socketRef.current) {
            socketRef.current.close();
          }
        };
      } catch (err) {
        setError(err);
      }
    }

    fetchArticles();
  }, []);

  useEffect(
    function () {
      async function fetchArticlesBySearch() {
        try {
          if (
            socketRef.current &&
            socketRef.current.readyState == WebSocket.OPEN
          ) {
            socketRef.current.send(
              JSON.stringify({
                action: "search",
                language: selectedLanguage,
                query: query,
              })
            );
          }
          socketRef.onmessage = (event) => {
            const data = JSON.parse(event.data);
            console.log(data);
            setArticles(Array.isArray(data) ? data : data.article || []);
          };
        } catch (err) {
          setError(err);
        }
      }
      async function fetchArticlesByLanguage() {
        try {
          if (
            socketRef.current &&
            socketRef.current.readyState == WebSocket.OPEN
          ) {
            socketRef.current.send(
              JSON.stringify({
                action: "changeLanguage",
                language: selectedLanguage,
              })
            );
          }
          socketRef.onmessage = (event) => {
            const data = JSON.parse(event.data);
            console.log(data);
            setArticles(Array.isArray(data) ? data : data.article || []);
          };
        } catch (err) {
          setError(err);
        }
      }

      if (query.length >= 3) {
        fetchArticlesBySearch();
      } else {
        fetchArticlesByLanguage();
      }
    },
    [selectedLanguage, query]
  );

  function handleSelectArticle(article) {
    if (selectedArtical) {
      setselectedArtical(null);
    }
    setselectedArtical(article);
  }
  function handleCloseArticle() {
    setselectedArtical(null);
  }
  function handleAddWatched(article) {
    setWatched((watched) => [...watched, article]);
  }

  return (
    <>
      <NavBar>
        <Logo />
        <Search query={query} setQuery={setQuery} />
        <NumResult articles={articles} />
        <LanguageSelector
          selectedLanguage={selectedLanguage}
          setSelectedLanguage={setSelectedLanguage}
        />
      </NavBar>
      <Main>
        <Box>
          {loading && <Loader />}
          {!loading && !error && (
            <ArticlesList
              articles={articles}
              onSelectArticle={handleSelectArticle}
            />
          )}
          {error && <ErrorMessage message={error} />}
        </Box>
        <Box>
          {selectedArtical ? (
            <ArticleDetails
              selectedArtical={selectedArtical}
              onCloseArticle={handleCloseArticle}
              key={selectedArtical.title}
              onAddWatched={handleAddWatched}
              watched={watched}
            />
          ) : (
            <>
              <Summary watched={watched} />
              <WatchedArticles watched={watched} />
            </>
          )}
        </Box>
      </Main>
    </>
  );
}
