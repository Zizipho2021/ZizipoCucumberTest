@echo off
echo ========================================
echo Git Repository Setup Script
echo ========================================
echo.

REM Navigate to project directory
cd /d "%~dp0"

echo Current directory: %CD%
echo.

REM Check if Git is installed
git --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Git is not installed!
    echo Please download and install Git from: https://git-scm.com/download/win
    pause
    exit /b 1
)

echo [OK] Git is installed
echo.

REM Initialize Git repository
echo Step 1: Initializing Git repository...
git init
if errorlevel 1 (
    echo [ERROR] Failed to initialize Git repository
    pause
    exit /b 1
)
echo [OK] Git repository initialized
echo.

REM Configure Git user (optional - uncomment and edit if needed)
REM echo Step 2: Configuring Git user...
REM git config user.name "Your Name"
REM git config user.email "your.email@example.com"
REM echo [OK] Git user configured
REM echo.

REM Add all files
echo Step 2: Adding files to Git...
git add .
if errorlevel 1 (
    echo [ERROR] Failed to add files
    pause
    exit /b 1
)
echo [OK] Files added
echo.

REM Show status
echo Step 3: Checking Git status...
git status
echo.

REM Create initial commit
echo Step 4: Creating initial commit...
git commit -m "Initial commit: Cucumber BDD Test Framework for NDOSI Automation"
if errorlevel 1 (
    echo [ERROR] Failed to create commit
    pause
    exit /b 1
)
echo [OK] Initial commit created
echo.

REM Rename branch to main
echo Step 5: Renaming branch to main...
git branch -M main
echo [OK] Branch renamed to main
echo.

echo ========================================
echo Git repository initialized successfully!
echo ========================================
echo.
echo NEXT STEPS:
echo 1. Create a new repository on GitHub
echo 2. Copy the repository URL
echo 3. Run: git remote add origin YOUR_GITHUB_URL
echo 4. Run: git push -u origin main
echo.
echo See GITHUB_SETUP_GUIDE.md for detailed instructions
echo.
pause

