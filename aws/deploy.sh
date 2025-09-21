#!/bin/bash

# FitTrack AWS Deployment Script
# This script deploys the FitTrack application to AWS using ECS and CloudFormation

set -e

# Configuration
ENVIRONMENT=${1:-dev}
REGION=${2:-us-east-1}
ACCOUNT_ID=$(aws sts get-caller-identity --query Account --output text)
STACK_NAME="fittrack-${ENVIRONMENT}"

echo "Deploying FitTrack to AWS..."
echo "Environment: ${ENVIRONMENT}"
echo "Region: ${REGION}"
echo "Account ID: ${ACCOUNT_ID}"
echo "Stack Name: ${STACK_NAME}"

# Check if AWS CLI is configured
if ! aws sts get-caller-identity > /dev/null 2>&1; then
    echo "Error: AWS CLI is not configured. Please run 'aws configure' first."
    exit 1
fi

# Create ECR repositories
echo "Creating ECR repositories..."
aws ecr create-repository --repository-name fittrack-backend --region ${REGION} || echo "Backend repository already exists"
aws ecr create-repository --repository-name fittrack-frontend --region ${REGION} || echo "Frontend repository already exists"

# Get ECR login token
echo "Logging in to ECR..."
aws ecr get-login-password --region ${REGION} | docker login --username AWS --password-stdin ${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com

# Build and push backend image
echo "Building and pushing backend image..."
cd ../backend
docker build -t fittrack-backend .
docker tag fittrack-backend:latest ${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com/fittrack-backend:latest
docker push ${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com/fittrack-backend:latest

# Build and push frontend image
echo "Building and pushing frontend image..."
cd ../frontend
docker build -t fittrack-frontend .
docker tag fittrack-frontend:latest ${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com/fittrack-frontend:latest
docker push ${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com/fittrack-frontend:latest

# Create secrets in AWS Secrets Manager
echo "Creating secrets in AWS Secrets Manager..."
aws secretsmanager create-secret \
    --name "fittrack/database/url" \
    --description "Database URL for FitTrack" \
    --secret-string "jdbc:oracle:thin:@fittrack-db.${ACCOUNT_ID}.${REGION}.rds.amazonaws.com:1521:XE" \
    --region ${REGION} || echo "Database URL secret already exists"

aws secretsmanager create-secret \
    --name "fittrack/database/username" \
    --description "Database username for FitTrack" \
    --secret-string "admin" \
    --region ${REGION} || echo "Database username secret already exists"

aws secretsmanager create-secret \
    --name "fittrack/database/password" \
    --description "Database password for FitTrack" \
    --secret-string "your_secure_password_here" \
    --region ${REGION} || echo "Database password secret already exists"

# Deploy CloudFormation stack
echo "Deploying CloudFormation stack..."
aws cloudformation deploy \
    --template-file cloudformation-template.yaml \
    --stack-name ${STACK_NAME} \
    --parameter-overrides Environment=${ENVIRONMENT} \
    --capabilities CAPABILITY_NAMED_IAM \
    --region ${REGION}

# Get stack outputs
echo "Getting stack outputs..."
ALB_DNS=$(aws cloudformation describe-stacks \
    --stack-name ${STACK_NAME} \
    --region ${REGION} \
    --query 'Stacks[0].Outputs[?OutputKey==`LoadBalancerDNS`].OutputValue' \
    --output text)

echo "Deployment completed successfully!"
echo "Application URL: http://${ALB_DNS}"
echo "Backend API URL: http://${ALB_DNS}/api"
echo ""
echo "Note: It may take a few minutes for the application to be fully available."
echo "You can check the ECS service status in the AWS Console."

