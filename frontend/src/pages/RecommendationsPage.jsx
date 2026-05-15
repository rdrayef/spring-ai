import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

export default function RecommendationsPage() {
  const [data, setData] = useState(null);

  useEffect(() => {
    api.get("/recommendations").then((response) => setData(response.data));
  }, []);

  return (
    <section>
      <PageHeader eyebrow="Spring AI" title="Personalized recommendations" subtitle="Suggestions built from your genres, reviews and reading history." />
      {data && (
        <div className="grid two-columns">
          <article className="card">
            <h3>Recommendation summary</h3>
            <p>{data.recommendationText}</p>
          </article>
          <article className="card">
            <h3>Suggested titles</h3>
            <ul className="simple-list">
              {data.suggestedTitles.map((title) => (
                <li key={title}>{title}</li>
              ))}
            </ul>
          </article>
        </div>
      )}
    </section>
  );
}
