# 🌌 Crossmint Challenge - Megaverse 

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)](https://java.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)
[![Crossmint](https://img.shields.io/badge/Crossmint-Challenge-purple?style=for-the-badge)](https://crossmint.com)

Programmatically create universes with 🪐 POLYanets, 🌙 SOLoons, and ☄️ COMETHs using Java.

## 🚀 Features

- **Phase 1**: X pattern Galaxy with POLYanets
- **Phase 2**: TODO
- **Galaxy Reset**: Catastrophe to destroy a galaxy


## 🛠️ Quick Start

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

#### Reset

This will delete all the POLYanets from the galaxy.

```bash
# Run Reset
./gradlew runReset
```

## Design patterns

## Performance Features

## Troubleshooting

### Common Issues
```bash

```

### License 
This project is licensed under the MIT License - see the LICENSE file for details.

