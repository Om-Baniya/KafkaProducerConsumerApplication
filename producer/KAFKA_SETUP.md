# Kafka Setup Instructions

## Option 1: Using Docker (Recommended)

If you have Docker installed, use the `docker-compose.yml` file in the project root:

```bash
docker-compose up -d
```

This will start:
- Zookeeper on port 2181
- Kafka broker on port 9092

## Option 2: Manual Kafka Setup on Windows

Run the provided batch script:

```bash
C:\Users\omdas\Downloads\start-kafka.bat
```

This script will:
1. Download Kafka 3.6.0
2. Start Zookeeper
3. Start Kafka Broker
4. Create the "Iconic" topic automatically

## Verify Kafka is Running

Check that Kafka is running on localhost:9092:

```bash
cd C:\Users\omdas\Downloads\kafka
bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092
```

You should see the "Iconic" topic listed.

## Create Topic Manually (if needed)

```bash
cd C:\Users\omdas\Downloads\kafka
bin\windows\kafka-topics.bat --create --topic Iconic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

## Running the Producer

1. Make sure Kafka is running
2. Start your Spring Boot Producer application
3. Send a test message:

```bash
curl -X POST http://localhost:8080/api/v1/kafka/addCourse ^
  -H "Content-Type: application/json" ^
  -d "{\"id\":1,\"name\":\"Java Spring Boot\",\"description\":\"Learn Spring Boot basics\",\"coursePrice\":99.99}"
```

You should get a successful response!

## Troubleshooting

- **Error: "Topic not present in metadata"** - Kafka broker is not running or not accessible
- **Connection refused** - Make sure Kafka is running on port 9092
- **Topic not found** - Create the topic using the kafka-topics command above

