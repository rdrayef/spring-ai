import { useEffect, useState } from "react";
import api from "../api/client";
import BookCard from "../components/BookCard";
import PageHeader from "../components/PageHeader";

export default function BooksPage() {
  const [books, setBooks] = useState([]);
  const [search, setSearch] = useState("");
  const [form, setForm] = useState({ title: "", author: "", genre: "", description: "", publishedYear: "" });

  const loadBooks = async (query = "") => {
    const { data } = await api.get("/books", { params: query ? { q: query } : {} });
    setBooks(data);
  };

  useEffect(() => {
    loadBooks();
  }, []);

  const createBook = async (event) => {
    event.preventDefault();
    await api.post("/books", {
      ...form,
      publishedYear: form.publishedYear ? Number(form.publishedYear) : null
    });
    setForm({ title: "", author: "", genre: "", description: "", publishedYear: "" });
    loadBooks(search);
  };

  return (
    <section>
      <PageHeader eyebrow="Catalog" title="Books and discoveries" subtitle="Search the shared collection or add a new title." />
      <div className="grid two-columns">
        <form className="card stack" onSubmit={createBook}>
          <h3>Add a book</h3>
          <input placeholder="Title" value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} />
          <input placeholder="Author" value={form.author} onChange={(e) => setForm({ ...form, author: e.target.value })} />
          <input placeholder="Genre" value={form.genre} onChange={(e) => setForm({ ...form, genre: e.target.value })} />
          <input placeholder="Published year" value={form.publishedYear} onChange={(e) => setForm({ ...form, publishedYear: e.target.value })} />
          <textarea placeholder="Description" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
          <button className="button" type="submit">
            Save book
          </button>
        </form>

        <div className="stack">
          <div className="card inline-form">
            <input placeholder="Search by title, author or genre" value={search} onChange={(e) => setSearch(e.target.value)} />
            <button className="button secondary" onClick={() => loadBooks(search)}>
              Search
            </button>
          </div>
          {books.map((book) => (
            <BookCard key={book.id} book={book} />
          ))}
        </div>
      </div>
    </section>
  );
}
