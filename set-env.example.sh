#!/bin/bash
# Shell script for setting environment variables on Linux and macOS
#
# To use this file:
# 1. Make a copy of it named 'set-env.sh'
# 2. Replace the placeholder values with your actual credentials.
# 3. Source the 'set-env.sh' script in your terminal before running the application:
#    source ./set-env.sh
# 4. The 'set-env.sh' file is included in .gitignore to keep your secrets safe.

echo "Setting environment variables for Moira Platform..."

export GOOGLE_CLIENT_ID="your-google-client-id"
export GOOGLE_CLIENT_SECRET="your-google-client-secret"
export LINKEDIN_CLIENT_ID="your-linkedin-client-id"
export LINKEDIN_CLIENT_SECRET="your-linkedin-client-secret"

echo "Environment variables set successfully."
echo "You can now run the application."
