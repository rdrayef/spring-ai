import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api/client";
import PageHeader from "../components/PageHeader";

export default function PublicProfilePage() {
  const { userId } = useParams();
  const [profile, setProfile] = useState(null);
  const [lists, setLists] = useState([]);

  const load = async () => {
    const [profileRes, listRes] = await Promise.all([
      api.get(`/users/${userId}/public`),
      api.get(`/users/${userId}/lists/public`)
    ]);
    setProfile(profileRes.data);
    setLists(listRes.data);
  };

  useEffect(() => {
    load();
  }, [userId]);

  const toggleFollow = async () => {
    if (!profile) return;
    const endpoint = profile.followedByCurrentUser ? "unfollow" : "follow";
    const { data } = await api.post(`/users/${userId}/${endpoint}`);
    setProfile(data);
  };

  if (!profile) return null;

  return (
    <section>
      <PageHeader
        eyebrow="Public profile"
        title={profile.username}
        subtitle={profile.bio || "A fellow book lover."}
        action={
          <button className="button" onClick={toggleFollow}>
            {profile.followedByCurrentUser ? "Unfollow" : "Follow"}
          </button>
        }
      />

      <div className="card">
        <p className="muted">Favorite genres: {(profile.favoriteGenres || []).join(", ") || "Not shared yet"}</p>
        <p className="muted">Followers: {profile.followersCount} • Following: {profile.followingCount}</p>
      </div>

      <div className="stack">
        {lists.map((list) => (
          <article className="card" key={list.id}>
            <h3>{list.name}</h3>
            <p>{list.description}</p>
            <p className="muted">{list.books.length} books</p>
          </article>
        ))}
      </div>
    </section>
  );
}
