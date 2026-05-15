import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

export default function ReadingListsPage() {
  const [lists, setLists] = useState([]);
  const [form, setForm] = useState({ name: "", description: "", isPublic: true });
  const [bookIds, setBookIds] = useState({});

  const load = async () => {
    const { data } = await api.get("/lists/me");
    setLists(data);
  };

  useEffect(() => {
    load();
  }, []);

  const createList = async (event) => {
    event.preventDefault();
    await api.post("/lists", form);
    setForm({ name: "", description: "", isPublic: true });
    load();
  };

  const addBook = async (listId) => {
    if (!bookIds[listId]) return;
    await api.post(`/lists/${listId}/books`, { bookId: Number(bookIds[listId]) });
    setBookIds({ ...bookIds, [listId]: "" });
    load();
  };

  return (
    <section>
      <PageHeader eyebrow="Reading lists" title="Curate and share collections" subtitle="Keep private study lists or public recommendation packs." />
      <form className="card stack" onSubmit={createList}>
        <input placeholder="List name" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} />
        <textarea placeholder="Description" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
        <label className="checkbox-row">
          <input type="checkbox" checked={form.isPublic} onChange={(e) => setForm({ ...form, isPublic: e.target.checked })} />
          Public list
        </label>
        <button className="button" type="submit">
          Create list
        </button>
      </form>

      <div className="stack">
        {lists.map((list) => (
          <article className="card" key={list.id}>
            <div className="post-meta">
              <strong>{list.name}</strong>
              <span className="tag">{list.isPublic ? "PUBLIC" : "PRIVATE"}</span>
            </div>
            <p>{list.description}</p>
            <p className="muted">{list.books.length} books in this list</p>
            <div className="inline-form">
              <input
                placeholder="Book id to add"
                value={bookIds[list.id] || ""}
                onChange={(e) => setBookIds({ ...bookIds, [list.id]: e.target.value })}
              />
              <button className="button secondary" onClick={() => addBook(list.id)} type="button">
                Add book
              </button>
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}
