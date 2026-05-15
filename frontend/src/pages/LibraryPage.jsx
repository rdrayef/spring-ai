import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

const statuses = ["WANT_TO_READ", "READING", "READ"];

export default function LibraryPage() {
  const [library, setLibrary] = useState([]);
  const [form, setForm] = useState({ bookId: "", status: "WANT_TO_READ" });

  const load = async () => {
    const { data } = await api.get("/library");
    setLibrary(data);
  };

  useEffect(() => {
    load();
  }, []);

  const submit = async (event) => {
    event.preventDefault();
    await api.post("/library", { bookId: Number(form.bookId), status: form.status });
    setForm({ bookId: "", status: "WANT_TO_READ" });
    load();
  };

  const remove = async (bookId) => {
    await api.delete("/library", { params: { bookId } });
    load();
  };

  return (
    <section>
      <PageHeader eyebrow="Personal library" title="Track your reading" subtitle="Maintain a simple reading history with statuses." />
      <form className="card inline-form" onSubmit={submit}>
        <input placeholder="Book id" value={form.bookId} onChange={(e) => setForm({ ...form, bookId: e.target.value })} />
        <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })}>
          {statuses.map((status) => (
            <option key={status} value={status}>
              {status}
            </option>
          ))}
        </select>
        <button className="button" type="submit">
          Save
        </button>
      </form>

      <div className="stack">
        {library.map((entry) => (
          <article className="card" key={entry.id}>
            <div className="post-meta">
              <strong>{entry.book.title}</strong>
              <span className="tag">{entry.status}</span>
            </div>
            <p className="muted">{entry.book.author}</p>
            <button className="button ghost" onClick={() => remove(entry.book.id)}>
              Remove
            </button>
          </article>
        ))}
      </div>
    </section>
  );
}
