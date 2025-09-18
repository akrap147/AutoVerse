import { getPosts, createPost } from "./api";

function formatTime(iso) {
  if (!iso) return '';
  try {
    return String(iso).replace('T', ' ').slice(0, 16);
  } catch {
    return String(iso);
  }
}

function renderPosts(posts) {
  const ul = document.getElementById('l');
  ul.innerHTML = '';
  (posts || []).forEach((p) => {
    const li = document.createElement('li');
    const text = (p.content || p.text || '').trim();
    const ts = p.createdAt ? ' \u00b7 ' + formatTime(p.createdAt) : '';
    li.textContent = text + ts;
    ul.appendChild(li);
  });
}

async function load() {
  try {
    const posts = await getPosts();
    renderPosts(posts);
  } catch (e) {
    console.error(e);
  }
}

async function onPostClick() {
  const box = document.getElementById('t');
  const v = box.value.trim();
  if (!v) return;
  try {
    await createPost(v);
    box.value = '';
    load();
  } catch (e) {
    console.error(e);
  }
}

documnet.addEventListener( 'DOMContentLoaded' , () => {
  document.getElementById('b').addEventListener('click', onPostClick);
})

document.addEventListener('DOMContentLoaded', () => {
  document.getElementById('b').addEventListener('click', onPostClick);
  load();
});

