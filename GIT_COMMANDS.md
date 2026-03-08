# Quick Git Commands for GitHub Setup

## 🚀 Initial Setup (One-Time)

### 1. Initialize Git Repository
```powershell
cd "C:\Users\cc\OneDrive\Desktop\NDOSI Automation\Cucumber\New folder\MyCucumberTasl"
git init
```

### 2. Configure Git (First Time Only)
```powershell
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

### 3. Add All Files
```powershell
git add .
```

### 4. Create First Commit
```powershell
git commit -m "Initial commit: Cucumber BDD Test Framework for NDOSI Automation"
```

### 5. Rename Branch to Main
```powershell
git branch -M main
```

### 6. Link to GitHub Repository
**Replace `YOUR_USERNAME` and `YOUR_REPO_NAME` with your actual values:**

```powershell
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
```

**Example:**
```powershell
git remote add origin https://github.com/johndoe/MyCucumberTasl.git
```

### 7. Push to GitHub
```powershell
git push -u origin main
```

---

## 📋 Copy-Paste Commands (All at Once)

**After creating GitHub repository, run these commands in PowerShell:**

```powershell
cd "C:\Users\cc\OneDrive\Desktop\NDOSI Automation\Cucumber\New folder\MyCucumberTasl"
git init
git add .
git commit -m "Initial commit: Cucumber BDD Test Framework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
git push -u origin main
```

⚠️ **Remember to replace `YOUR_USERNAME` and `YOUR_REPO_NAME`!**

---

## 🔄 Regular Updates (After Initial Setup)

When you make changes to your code:

```powershell
git add .
git commit -m "Your commit message describing the changes"
git push
```

---

## ✅ Verify Commands

### Check Git Status
```powershell
git status
```

### View Commit History
```powershell
git log --oneline
```

### Check Remote URL
```powershell
git remote -v
```

---

## 🆘 If Something Goes Wrong

### Start Over (Remove Git and Re-initialize)
```powershell
Remove-Item -Recurse -Force .git
git init
```

### Change Remote URL
```powershell
git remote set-url origin https://github.com/NEW_USERNAME/NEW_REPO_NAME.git
```

### Undo Last Commit (Keep Changes)
```powershell
git reset --soft HEAD~1
```

---

## 📱 Alternative: Use GitHub Desktop

Instead of command line, you can use GitHub Desktop:

1. Download: https://desktop.github.com/
2. Install and sign in
3. Click "Add" → "Add existing repository"
4. Browse to your project folder
5. Click "Publish repository"
6. Done! ✅

---

## 🔐 Authentication

When pushing to GitHub, you'll need to authenticate:

### Option 1: Personal Access Token
1. Go to GitHub → Settings → Developer settings → Personal access tokens
2. Generate new token with 'repo' scope
3. Use token as password when prompted

### Option 2: GitHub Desktop
- No manual authentication needed
- Everything handled through the app

---

## 📚 Your Repository URL

After creating on GitHub, your repository URL will be:

```
https://github.com/YOUR_USERNAME/MyCucumberTasl
```

Share this URL with others to give them access to your code!

---

## 🎯 What's Included in GitHub

These files WILL be uploaded:
✅ Source code (`src/`)
✅ Feature files (`src/test/resources/features/`)
✅ POM.xml (Maven configuration)
✅ TestNG XML files
✅ README.md
✅ Documentation files

These files WILL NOT be uploaded (excluded by .gitignore):
❌ `target/` folder (build artifacts)
❌ `test-outputs/` (test reports)
❌ `Reports/` (Cucumber reports)
❌ `generated_emails.json` (dynamic data)
❌ `.idea/` (IDE settings)
❌ Compiled `.class` files

This is correct! You don't want to upload temporary files and build artifacts.

