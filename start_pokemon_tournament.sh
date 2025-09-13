#!/bin/bash

#./mvnw clean package

# Stop the running Docker containers
#docker stop $(docker ps -q)

#docker rm $(docker ps -aq)

# Run docker compose up
docker compose up --build