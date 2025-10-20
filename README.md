# 🌌 Crossmint Challenge - Megaverse 

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)](https://java.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)
[![Crossmint](https://img.shields.io/badge/Crossmint-Challenge-purple?style=for-the-badge)](https://crossmint.com)

Programmatically create and prints universes with 🪐 POLYanets, 🌙 SOLoons, and ☄️ COMETHs using Java.

## Challenge Features

- **Phase 1**: X pattern Galaxy with POLYanets
- **Phase 2**: Read goal from api and print it using the api
- **Galaxy Reset**: Catastrophe to destroy a galaxy


## Quick Start

### Prerequisites
```bash
java -version  # >= 17
```

### Installation
```bash
git clone https://github.com/your-username/megaverse-creator.git
cd megaverse-creator
```

### Configuration

Before running the application, you need to set your `CANDIDATE_ID` AND `MEGAVERSE_API_URL` as an environment variable.

**For Windows (PowerShell):**
```powershell
$env:CANDIDATE_ID="your_candidate_id"
$env:MEGAVERSE_API_URL="https://challenge.crossmint.io/api"
```

**For Linux/macOS:**
```bash
export CANDIDATE_ID="your_candidate_id"
export MEGAVERSE_API_URL="https://challenge.crossmint.io/api"
```
*Replace `"your_candidate_id"` with the actual ID you received for the challenge.*

### Execution

To run the different phases of the challenge, use the following Gradle tasks:

#### Phase 1

This will create the X-shaped pattern of POLYanets.

```bash
# Run Phase 1
./gradlew runPhase1
```

#### Phase 2

This will read the goal from the API and print it, then create the specified celestial bodies.

```bash
# Run Phase 2
./gradlew runPhase2
```

#### Reset

This will delete all the POLYanets from the galaxy. Be carefully it's a heavy operation

```bash
# Run Reset
./gradlew runResetPhase1
./gradlew runResetPhase2
```

## Design patterns

- **Strategy Pattern**: Used for different astral bodies API request body construction.
- **Decorator Pattern**: `MegaverseAsyncDecoratorApiClient` decorates the `MegaverseApiClient` to provide asynchronous behavior.
- **Factory Method**: Potentially used for creating different types of celestial bodies.
- **Redirect Cache**: Simple redirect cache to save request with permanent redirects.
- **Retry**: Simple retry implementation in api calls.

## Performance Features

- **Asynchronous API Calls**: The `MegaverseAsyncDecoratorApiClient` allows for non-blocking API requests, improving overall performance by not waiting for each individual API call to complete before sending the next one. This is crucial when dealing with a large number of celestial bodies.
- **Batch Processing**: Although not explicitly implemented as a batching mechanism, the asynchronous nature allows for a form of concurrent processing of multiple requests.

## Troubleshooting

### Common Issues

- **`CANDIDATE_ID` or `MEGAVERSE_API_URL` not set**: Ensure that the environment variables are correctly set before running the application.
- **API Rate Limits**: If you encounter issues with too many requests, the API might be rate-limiting your calls. The asynchronous implementation includes a delay to mitigate this, but excessive rapid calls might still be an issue.

### License 
This project is licensed under the MIT License - see the LICENSE file for details.
