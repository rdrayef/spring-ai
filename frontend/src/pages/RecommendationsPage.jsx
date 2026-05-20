import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

const coverImages = [
  "data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 320 420'><defs><linearGradient id='g' x1='0' x2='1' y1='0' y2='1'><stop stop-color='%23d98f5b'/><stop offset='1' stop-color='%238a4b2a'/></linearGradient></defs><rect width='320' height='420' rx='30' fill='url(%23g)'/><circle cx='248' cy='84' r='46' fill='rgba(255,255,255,0.24)'/><path d='M70 110h112c19 0 34 15 34 34v136c0 14-11 25-25 25H85c-14 0-25-11-25-25V135c0-14 11-25 25-25z' fill='rgba(255,248,240,0.82)'/><path d='M92 135h80' stroke='%238a4b2a' stroke-width='12' stroke-linecap='round'/><path d='M92 172h98' stroke='%238a4b2a' stroke-width='12' stroke-linecap='round' opacity='.65'/><path d='M92 210h70' stroke='%238a4b2a' stroke-width='12' stroke-linecap='round' opacity='.5'/><text x='60' y='356' fill='white' font-family='Georgia, serif' font-size='34' font-weight='700'>Readers'</text><text x='60' y='392' fill='white' font-family='Georgia, serif' font-size='34' font-weight='700'>Pick</text></svg>",
  "data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 320 420'><defs><linearGradient id='g' x1='0' x2='1' y1='0' y2='1'><stop stop-color='%235a7d6b'/><stop offset='1' stop-color='%232f4f45'/></linearGradient></defs><rect width='320' height='420' rx='30' fill='url(%23g)'/><rect x='38' y='56' width='244' height='140' rx='24' fill='rgba(255,255,255,0.16)'/><path d='M72 160c28-50 52-75 72-75 21 0 43 19 70 58' fill='none' stroke='%23f6eddc' stroke-width='16' stroke-linecap='round'/><circle cx='113' cy='111' r='16' fill='%23f6eddc'/><text x='42' y='286' fill='white' font-family='Georgia, serif' font-size='30' font-weight='700'>Quiet</text><text x='42' y='322' fill='white' font-family='Georgia, serif' font-size='30' font-weight='700'>Shelves</text><text x='42' y='370' fill='rgba(255,255,255,0.78)' font-family='Arial, sans-serif' font-size='16'>curated for your taste</text></svg>",
  "data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 320 420'><defs><linearGradient id='g' x1='0' x2='1' y1='0' y2='1'><stop stop-color='%23f0c56b'/><stop offset='1' stop-color='%23b46f29'/></linearGradient></defs><rect width='320' height='420' rx='30' fill='url(%23g)'/><rect x='60' y='82' width='198' height='236' rx='26' fill='rgba(80,42,18,0.14)' stroke='rgba(255,255,255,0.28)' stroke-width='3'/><path d='M104 128h110' stroke='white' stroke-width='14' stroke-linecap='round'/><path d='M104 168h88' stroke='white' stroke-width='14' stroke-linecap='round' opacity='.76'/><path d='M104 208h96' stroke='white' stroke-width='14' stroke-linecap='round' opacity='.58'/><path d='M96 268c18-26 40-39 66-39 31 0 56 15 73 45' fill='none' stroke='%23552e13' stroke-width='12' stroke-linecap='round'/><text x='62' y='354' fill='%23552e13' font-family='Georgia, serif' font-size='32' font-weight='700'>Next</text><text x='62' y='388' fill='%23552e13' font-family='Georgia, serif' font-size='32' font-weight='700'>Chapter</text></svg>"
];

export default function RecommendationsPage() {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadRecommendations = async () => {
      try {
        const response = await api.get("/recommendations");
        setData(response.data);
      } catch (requestError) {
        setError("Recommendations are unavailable right now. Try again after restarting the backend.");
      } finally {
        setLoading(false);
      }
    };

    loadRecommendations();
  }, []);

  const suggestedTitles = data?.suggestedTitles ?? [];

  return (
    <section className="recommendations-page">
      <PageHeader eyebrow="Spring AI" title="Personalized recommendations" subtitle="Suggestions built from your genres, reviews and reading history." />
      {loading && <article className="card empty-state">Loading recommendations...</article>}

      {error && !loading && <article className="card empty-state error-text">{error}</article>}

      {data && !loading && !error && (
        <div className="stack recommendations-layout">
          <div className="grid recommendations-hero">
            <article className="card recommendation-summary-card">
              <p className="eyebrow">AI Summary</p>
              <h3>Your next reading lane</h3>
              <p className="recommendation-copy">{data.recommendationText}</p>
              <div className="recommendation-metrics">
                <div className="metric-pill">
                  <strong>{suggestedTitles.length}</strong>
                  <span>tailored picks</span>
                </div>
                <div className="metric-pill">
                  <strong>Based on</strong>
                  <span>genres, reviews, history</span>
                </div>
              </div>
            </article>

            <article className="card recommendation-visual-card">
              <div className="cover-stack" aria-hidden="true">
                {coverImages.map((image, index) => (
                  <img
                    key={image}
                    className={`cover-art cover-art-${index + 1}`}
                    src={image}
                    alt=""
                  />
                ))}
              </div>
              <div className="visual-copy">
                <p className="eyebrow">Reading Mood</p>
                <h3>Fresh shelves for your profile</h3>
                <p className="muted">A slightly richer recommendation view with visual cues instead of plain bullets.</p>
              </div>
            </article>
          </div>

          <article className="card">
            <div className="section-heading">
              <div>
                <p className="eyebrow">Suggested Titles</p>
                <h3>Books to queue next</h3>
              </div>
            </div>
            <div className="recommendation-grid">
              {suggestedTitles.map((title, index) => (
                <article className="recommendation-book-card" key={title}>
                  <img className="recommendation-book-image" src={coverImages[index % coverImages.length]} alt="" />
                  <div className="recommendation-book-body">
                    <span className="tag">Pick {index + 1}</span>
                    <h4>{title}</h4>
                    <p className="muted">Selected to align with the reading signals currently available in your account.</p>
                  </div>
                </article>
              ))}
            </div>
          </article>
        </div>
      )}
    </section>
  );
}
