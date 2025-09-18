const API_BASE = 'http://localhost:8080';

export async function getPosts() {
  const res = await fetch(`${API_BASE}/posts`, { headers : {Accept: 'application/json'}});
  if (!res.ok) throw new Error(`GET /posts failed: ${res.status}`);
  return res.json();
}

export async function createPost(content) {
  const res = await fetch(`${API_BASE}/posts`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
    body: JSON.stringify({ content }),
  });
  if (!res.ok) throw new Error(`POST /posts failed: ${res.status}`);
  return res.json();
}