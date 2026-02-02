export async function getFeed(userId) {
  const res = await fetch(`http://localhost:8080/feed/${userId}`);
  return res.json();
}
