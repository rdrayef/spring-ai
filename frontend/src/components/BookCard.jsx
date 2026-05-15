import { Link } from "react-router-dom";

export default function BookCard({ book, extra }) {
  return (
    <article className="card book-card">
      <div>
        <p className="tag">{book.genre || "General"}</p>
        <h3>{book.title}</h3>
        <p className="muted">by {book.author}</p>
        {book.description && <p>{book.description}</p>}
      </div>
      <div className="card-footer">
        <Link className="button secondary" to={`/books/${book.id}`}>
          Details
        </Link>
        {extra}
      </div>
    </article>
  );
}
