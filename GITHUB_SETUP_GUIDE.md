# GitHub Repository Setup Guide

Follow these steps to add your Cucumber Test Framework project to GitHub.

## Prerequisites

1. **Git Installation**: Ensure Git is installed on your system
   - Download from: https://git-scm.com/download/win
   - Verify installation: Open PowerShell and run `git --version`

2. **GitHub Account**: Create a free account at https://github.com if you don't have one

## Step-by-Step Instructions

### 1. Create a New GitHub Repository

1. Go to https://github.com
2. Click the **"+"** icon in the top-right corner
3. Select **"New repository"**
4. Fill in the details:
   - **Repository name**: `MyCucumberTasl` (or your preferred name)
   - **Description**: "Cucumber BDD Test Framework for NDOSI Simplified Automation"
   - **Visibility**: Choose Public or Private
   - ⚠️ **DO NOT** initialize with README (we already have one)
   - ⚠️ **DO NOT** add .gitignore (we already have one)
5. Click **"Create repository"**

### 2. Initialize Local Git Repository

Open PowerShell and navigate to your project directory:

```powershell
cd "C:\Users\cc\OneDrive\Desktop\NDOSI Automation\Cucumber\New folder\MyCucumberTasl"
```

Initialize Git repository:

```powershell
git init
```

### 3. Configure Git (First Time Only)

If you haven't configured Git before, set your name and email:

```powershell
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

### 4. Add Files to Git

Add all project files to Git:

```powershell
git add .
```

Check what will be committed:

```powershell
git status
```

### 5. Create Initial Commit

Commit all files with a message:

```powershell
git commit -m "Initial commit: Cucumber BDD Test Framework for NDOSI Automation"
```

### 6. Link to GitHub Repository

Add your GitHub repository as the remote origin (replace `YOUR_USERNAME` and `YOUR_REPO_NAME`):

```powershell
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
```

**Example:**
```powershell
git remote add origin https://github.com/johndoe/MyCucumberTasl.git
```

Verify remote was added:

```powershell
git remote -v
```

### 7. Rename Branch to 'main' (if needed)

GitHub uses 'main' as the default branch name:

```powershell
git branch -M main
```

### 8. Push to GitHub

Push your code to GitHub:

```powershell
git push -u origin main
```

**Note**: You may be prompted to authenticate with GitHub:
- Option A: Use GitHub Personal Access Token (recommended)
- Option B: Use GitHub Desktop app
- Option C: Set up SSH keys

### 9. Verify Upload

1. Go to your GitHub repository URL
2. Refresh the page
3. You should see all your files uploaded

## 🔐 Authentication Options

### Option 1: Personal Access Token (Recommended)

1. Go to GitHub Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Click **"Generate new token"** → **"Generate new token (classic)"**
3. Give it a name: "Cucumber Test Framework"
4. Select scopes: Check **"repo"** (full control of private repositories)
5. Click **"Generate token"**
6. **COPY THE TOKEN** immediately (you won't see it again!)
7. When pushing, use the token as your password

### Option 2: GitHub Desktop

1. Download and install GitHub Desktop: https://desktop.github.com/
2. Sign in with your GitHub account
3. Add your local repository: File → Add Local Repository
4. Select your project folder
5. Click "Publish repository"

### Option 3: SSH Keys

1. Generate SSH key:
   ```powershell
   ssh-keygen -t ed25519 -C "your.email@example.com"
   ```
2. Copy the public key:
   ```powershell
   cat ~/.ssh/id_ed25519.pub
   ```
3. Add to GitHub: Settings → SSH and GPG keys → New SSH key
4. Change remote URL to SSH:
   ```powershell
   git remote set-url origin git@github.com:YOUR_USERNAME/YOUR_REPO_NAME.git
   ```

## 📋 Quick Reference - Common Git Commands

### Daily Workflow

```powershell
# Check status
git status

# Add all changes
git add .

# Add specific file
git add path/to/file

# Commit changes
git commit -m "Your commit message"

# Push to GitHub
git push

# Pull latest changes
git pull
```

### Branching

```powershell
# Create new branch
git checkout -b feature/new-feature

# Switch to existing branch
git checkout main

# List all branches
git branch

# Push new branch to GitHub
git push -u origin feature/new-feature
```

### Undoing Changes

```powershell
# Discard changes in working directory
git checkout -- filename

# Unstage file
git reset HEAD filename

# Undo last commit (keep changes)
git reset --soft HEAD~1

# View commit history
git log --oneline
```

## 🚫 Files Excluded from Git

The following files/folders are automatically ignored (see `.gitignore`):

- `target/` - Maven build output
- `test-outputs/` - Test reports
- `Reports/` - Cucumber reports
- `generated_emails.json` - Dynamic test data
- `.idea/` - IntelliJ IDEA settings
- `*.class` - Compiled Java files
- `*.log` - Log files

## 📝 Recommended Commit Message Format

```
<type>: <description>

[optional body]
[optional footer]
```

**Types:**
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation changes
- `test`: Adding or updating tests
- `refactor`: Code refactoring
- `style`: Code style changes (formatting)
- `chore`: Maintenance tasks

**Examples:**
```
feat: Add delete user functionality
fix: Resolve login page element locator issue
test: Add admin panel navigation test
docs: Update README with installation steps
```

## 🔄 Keeping Your Repository Updated

After making changes to your code:

```powershell
# 1. Check what changed
git status

# 2. Add changes
git add .

# 3. Commit with descriptive message
git commit -m "feat: Add new test scenarios for user management"

# 4. Push to GitHub
git push
```

## 🆘 Troubleshooting

### Problem: "fatal: not a git repository"
**Solution:** Run `git init` in your project directory

### Problem: "failed to push some refs"
**Solution:** Pull first, then push:
```powershell
git pull origin main --allow-unrelated-histories
git push origin main
```

### Problem: Authentication failed
**Solution:** Use Personal Access Token instead of password

### Problem: Large files error
**Solution:** Check `.gitignore` is properly excluding test reports and build artifacts

### Problem: Merge conflicts
**Solution:**
```powershell
git pull
# Resolve conflicts in files
git add .
git commit -m "Resolve merge conflicts"
git push
```

## 📚 Additional Resources

- [GitHub Documentation](https://docs.github.com/)
- [Git Cheat Sheet](https://education.github.com/git-cheat-sheet-education.pdf)
- [Pro Git Book](https://git-scm.com/book/en/v2)

## ✅ Checklist

Before pushing to GitHub, verify:

- [ ] `.gitignore` file is present
- [ ] `README.md` is complete and accurate
- [ ] No sensitive data (passwords, tokens) in code
- [ ] Test reports are excluded (in `.gitignore`)
- [ ] All code compiles without errors: `mvn clean compile`
- [ ] Tests pass locally: `mvn test`
- [ ] Commit message is descriptive

---

**Need Help?** 
- GitHub Support: https://support.github.com/
- Stack Overflow: https://stackoverflow.com/questions/tagged/git

**Your Repository URL Pattern:**
```
https://github.com/YOUR_USERNAME/MyCucumberTasl
```

**Clone Command for Others:**
```powershell
git clone https://github.com/YOUR_USERNAME/MyCucumberTasl.git
```

