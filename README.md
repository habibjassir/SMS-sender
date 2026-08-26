# Twilio SMS CLI

## Overview
A command-line Java application that sends SMS messages through the Twilio API.
## Requirements
- Java 17+
- Maven 3.9+
- A Twilio account
- A Twilio phone number capable of sending SMS
## Setup
```
git clone https://github.com/habibjassir/Twilio-SMS-CLI

cd Twilio-SMS-CLI

mvn clean compile
````
## Configuration
```
export ACCOUNT_SID="your_account_sid"

export AUTH_TOKEN="your_auth_token"

export TWILIO_PHONE_NUMBER="+1XXXXXXXXXX"
```
DO NOT commit your Twilio credentials to the repository.
## Usage
`mvn exec:java -Dexec.args='"+16045551234" "Hello from my Java application"'
`
## How It Works
    CLI arguments

    ↓

    messagesSMS.main()

    ↓

    Twilio SDK

    ↓

    Twilio REST API

    ↓

    SMS
## Project Structure
````
Twilio-SMS-CLI/
├── src/
│   └── main/
│       └── java/
│           └── messagesSMS.java
├── pom.xml
├── .gitignore
└── README.md
````
## Limitations
- Basic CLI
- No GUI
- No persistence
- No automated tests
- Requires a Twilio account
