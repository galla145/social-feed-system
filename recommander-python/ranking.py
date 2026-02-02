def rank_posts(posts):
    return sorted(posts, key=lambda p: p.get("createdAt"), reverse=True)
