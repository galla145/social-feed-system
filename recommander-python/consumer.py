from kafka import KafkaConsumer
import json
from ranking import rank_posts

consumer = KafkaConsumer(
    "posts",
    bootstrap_servers="kafka:9092",
    value_deserializer=lambda m: json.loads(m.decode())
)

for msg in consumer:
    ranked = rank_posts([msg.value])
    print("Ranked:", ranked)
