#!/bin/bash

# Start services in order
cd "$(dirname "$0")"

echo "Starting Discovery Server..."
java -jar discovery-server/target/discovery-server-0.0.1-SNAPSHOT.war > logs/discovery-server.log 2>&1 &
DISCOVERY_PID=$!
echo "Discovery Server started with PID: $DISCOVERY_PID"
sleep 10

echo "Starting Budget Service..."
java -jar budget-service/target/budget-service-0.0.1-SNAPSHOT.war > logs/budget-service.log 2>&1 &
BUDGET_PID=$!
echo "Budget Service started with PID: $BUDGET_PID"
sleep 5

echo "Starting Notification Service..."
java -jar notification-service/target/notification-service-0.0.1-SNAPSHOT.war > logs/notification-service.log 2>&1 &
NOTIFICATION_PID=$!
echo "Notification Service started with PID: $NOTIFICATION_PID"
sleep 5

echo "Starting Expense Service..."
java -jar expense-service/target/expense-service-0.0.1-SNAPSHOT.war > logs/expense-service.log 2>&1 &
EXPENSE_PID=$!
echo "Expense Service started with PID: $EXPENSE_PID"
sleep 5

echo "Starting Gateway..."
java -jar gateway/target/gateway-0.0.1-SNAPSHOT.war > logs/gateway.log 2>&1 &
GATEWAY_PID=$!
echo "Gateway started with PID: $GATEWAY_PID"

echo ""
echo "All services started!"
echo "Discovery Server: http://localhost:8761"
echo "Budget Service: http://localhost:8081"
echo "Expense Service: http://localhost:8082"
echo "Notification Service: http://localhost:8083"
echo "Gateway: http://localhost:8080"
echo ""
echo "PIDs: Discovery=$DISCOVERY_PID, Budget=$BUDGET_PID, Notification=$NOTIFICATION_PID, Expense=$EXPENSE_PID, Gateway=$GATEWAY_PID"
echo "To stop all services, run: kill $DISCOVERY_PID $BUDGET_PID $NOTIFICATION_PID $EXPENSE_PID $GATEWAY_PID"

