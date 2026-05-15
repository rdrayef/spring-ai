import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

export default function HomePage() {
  const [feed, setFeed] = useState([]);
  const [form, setForm] = useState({ content: "", bookId: "" });

  const loadFeed = async () => {
    const { data } = await api.get("/posts/feed");
    setFeed(data);
  };

  useEffect(() => {
    loadFeed();
  }, []);

  const handleSubmit = async (event) => {
    event.preventDefault();
    await api.post("/posts", {
      content: form.content,
      bookId: form.bookId ? Number(form.bookId) : null
    });
    setForm({ content: "", bookId: "" });
    loadFeed();
  };

  return (
    <section>
      <PageHeader eyebrow="Community feed" title="What readers are sharing" subtitle="Posts from people you follow appear here." />
      <form className="card composer" onSubmit={handleSubmit}>
        <textarea placeholder="Share a reading update..." value={form.content} onChange={(e) => setForm({ ...form, content: e.target.value })} />
        <div className="inline-form">
          <input placeholder="Optional book id" value={form.bookId} onChange={(e) => setForm({ ...form, bookId: e.target.value })} />
          <button className="button" type="submit">
            Publish
          </button>
        </div>
      </form>

      <div className="stack">
        {feed.map((post) => (
          <article className="card" key={post.id}>
            <div className="post-meta">
              <strong>{post.authorUsername}</strong>
              <span className="muted">{new Date(post.createdAt).toLocaleString()}</span>
            </div>
            <p>{post.content}</p>
            {post.book && <p className="tag">Book: {post.book.title}</p>}
            {post.comments.length > 0 && (
              <div className="comments">
                {post.comments.map((comment) => (
                  <p key={comment.id}>
                    <strong>{comment.authorUsername}:</strong> {comment.content}
                  </p>
                ))}
              </div>
            )}
          </article>
        ))}
      </div>
    </section>
  );
}
