# Jackpot Backend Service

A Spring Boot backend service that manages jackpot contributions and rewards through Kafka messaging.


## Build and Run

```bash
# Start a kafka cluster on docker
docker compose up -d

# Build the project
./gradlew build

# Run with default profile (embedded Kafka)
./gradlew bootRun

# Run tests
./gradlew test
```

## API Usage

### 1. Publish a Bet

```bash
curl -X POST http://localhost:8080/api/bets \
  -H "Content-Type: application/json" \
  -d '{
    "betId": "BET_001",
    "userId": "USER_001", 
    "jackpotId": "JACKPOT_001",
    "betAmount": 100.00
  }'
```

### 2. Evaluate Jackpot Reward

```bash
curl http://localhost:8080/api/jackpots/evaluate/BET_001
```

Response:
```json
{
  "betId": "BET_001",
  "hasWon": false,
  "rewardAmount": 0
}
```

## Sample Data

The application initializes with two sample jackpots:

- **JACKPOT_001**: Fixed 5% contribution, 0.1% win chance
- **JACKPOT_002**: Variable contribution/reward, 100% win chance at 10k pool

### Database Access

H2 Console available at: http://localhost:8080/h2-console
- URL: `jdbc:h2:mem:jackpotdb`
- Username: `sa`
- Password: `password`
 