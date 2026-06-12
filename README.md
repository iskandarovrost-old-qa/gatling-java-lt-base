# Project Description
This project presents SIMPLE API load-testing based on Gatling and Java

Services which could be tested by the use of this project are:
* "Article Parser" which is in https://github.com/iskandarovrost-old-qa/ParserMicroservice
* Simple service with one endpoint which is integrated to an auth service, so it shoul be mocked
The mock of external authentication service might be started

###  The load-testing
#### com.iskandarov.lt.ncode
This is a simple framework to simplify simple load-testing by simple scenarios (User logs in, do some actions and logs out)
Scenarios are used(not just isolated method) as the SUT/Service have several methods.
##### Config class
Helps to get environment variables and get properties if they are presented

##### ExternalServerMock
The mock starts the service which responses by 200 on the following requests


### Features
#### DirectGraphiteSender 
Helps to send custom metrics to (some another) Graphite

#### Profiles
Helps to specify load profile in a shorter format and reuse it


## Quickstart
1) run `mvn gatling:test`
2) do the needfulls





### Documentation
The `Readme.md` file

### The load-tests


### Deployment
...




