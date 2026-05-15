import { useEffect, useState } from "react";
import api from "../api/client";
import PageHeader from "../components/PageHeader";
import { useAuth } from "../context/AuthContext";

export default function MyProfilePage() {
  const { setUser } = useAuth();
  const [profile, setProfile] = useState(null);
  const [bio, setBio] = useState("");
  const [genres, setGenres] = useState("");

  const loadProfile = async () => {
    const { data } = await api.get("/users/me");
    setProfile(data);
    setBio(data.bio || "");
    setGenres((data.favoriteGenres || []).join(", "));
    setUser(data);
  };

  useEffect(() => {
    loadProfile();
  }, []);

  const saveProfile = async (event) => {
    event.preventDefault();
    const payload = {
      bio,
      favoriteGenres: genres
        .split(",")
        .map((item) => item.trim())
        .filter(Boolean)
    };
    const { data } = await api.patch("/users/me", payload);
    setProfile(data);
    setUser(data);
  };

  const handlePhoto = async (event) => {
    const file = event.target.files?.[0];
    if (!file) return;
    const formData = new FormData();
    formData.append("file", file);
    const { data } = await api.post("/users/me/photo", formData);
    setProfile(data);
    setUser(data);
  };

  if (!profile) return null;

  return (
    <section>
      <PageHeader eyebrow="My profile" title={profile.username} subtitle="Manage your public reader identity." />
      <div className="grid two-columns">
        <article className="card profile-card">
          {profile.profilePhotoPath ? <img alt={profile.username} className="avatar" src={`http://localhost:8080${profile.profilePhotoPath}`} /> : <div className="avatar placeholder">{profile.username[0]}</div>}
          <p>{profile.bio || "No bio yet."}</p>
          <p className="muted">Followers: {profile.followersCount} • Following: {profile.followingCount}</p>
          <label className="button secondary">
            Upload photo
            <input hidden type="file" onChange={handlePhoto} />
          </label>
        </article>

        <form className="card stack" onSubmit={saveProfile}>
          <textarea placeholder="Tell readers a little about yourself" value={bio} onChange={(e) => setBio(e.target.value)} />
          <input placeholder="Favorite genres, separated by commas" value={genres} onChange={(e) => setGenres(e.target.value)} />
          <button className="button" type="submit">
            Save profile
          </button>
        </form>
      </div>
    </section>
  );
}
