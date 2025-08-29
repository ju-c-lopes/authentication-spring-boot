# PowerShell environment script for Moira Platform
#
# To use this file:
# 1. Make a copy of it named 'set-env.ps1'
# 2. Replace the placeholder values with your actual credentials.
# 3. The 'set-env.ps1' file is included in .gitignore to keep your secrets safe.

Write-Host "Setting environment variables for Moira Platform..."

$env:GOOGLE_CLIENT_ID="your-google-client-id"
$env:GOOGLE_CLIENT_SECRET="your-google-client-secret"
$env:LINKEDIN_CLIENT_ID="your-linkedin-client-id"
$env:LINKEDIN_CLIENT_SECRET="your-linkedin-client-secret"

Write-Host "Environment variables set successfully."
Write-Host "You can now run the application."
