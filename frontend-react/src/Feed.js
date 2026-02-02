import { useEffect, useState } from "react";
import { getFeed } from "./api";

export default function Feed() {
  const [posts, setPosts] = useState([]);

  useEffect(() => {
    getFeed(1).then(setPosts);
  }, []);

  return (
    <div>
      {posts.map(p => <div key={p.id}>{p.content}</div>)}
    </div>
  );
}
