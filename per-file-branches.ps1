# per-file-branches.ps1
Set-StrictMode -Version Latest
Write-Host "Baþlat: $(Get-Date)"

# Repo yolunu göster
Write-Host "Repo: $(Get-Location)"

function Run-Git([string]$args) {
    try {
        Write-Host "git $args"
        $out = git $args 2>&1
        if ($LASTEXITCODE -ne 0) {
            Write-Host "!! GIT HATA: git $args ->"
            Write-Host $out
            return $null
        }
        return $out
    } catch {
        Write-Host "!! EXCEPTION git $args: $_"
        return $null
    }
}

# Commit kontrolü
$hasCommits = Run-Git("rev-parse --verify HEAD")
if (-not $hasCommits) {
    Write-Host ""
    Write-Host "Repo'da henüz commit yok. Lütfen önce initial commit yap ve tekrar çalýþtýr."
    Write-Host 'Örnek: git add . ; git commit --author="Eren Coþkun <eren@local>" -m "Initial commit: add project files" ; git push -u origin main'
    exit 0
}

Run-Git("fetch origin")
if (-not (Run-Git("rev-parse --verify main"))) {
    Run-Git("branch -M main")
}
Run-Git("checkout main")
Run-Git("pull origin main")

$modified = Run-Git("diff --name-only")
$untracked = Run-Git("ls-files --others --exclude-standard")

$files = @()
if ($modified)  { $files += $modified -split "`n" }
if ($untracked) { $files += $untracked -split "`n" }
$files = $files | ForEach-Object { $_.Trim() } | Where-Object { $_ -ne "" } | Sort-Object -Unique

if (-not $files -or $files.Count -eq 0) {
    Write-Host "Ýzlenen deðiþiklik veya untracked dosya yok."
    exit 0
}

$counter = 1
foreach ($f in $files) {
    Write-Host ""
    Write-Host "=== Ýþlem: $counter / $($files.Count) ==="
    Write-Host "Dosya: $f"
    $safe = ($f -replace '[\\\/]', '-') -replace '[^a-zA-Z0-9\-_\.]', '-'
    $branch = "change-$counter-$safe"
    Write-Host "Branch: $branch"

    Run-Git("checkout -b $branch")
    Run-Git("add -- `"$f`"")

    $msg = ('Change {0}: update {1}' -f $counter, $f)
    Run-Git("commit --author=`"Eren Coþkun <eren@local>`" -m `"$msg`"")

    Run-Git("push -u origin $branch")

    if (Get-Command gh -ErrorAction SilentlyContinue) {
        try {
            gh pr create --title $msg --body "Auto PR for $f" --base main --head $branch --fill
            gh pr merge $branch --merge --delete-branch --confirm 2>$null
            Write-Host "PR oluþturma/merge denendi."
        } catch {
            Write-Host "gh ile PR/merge sýrasýnda hata: $_"
        }
    } else {
        Write-Host "Elle PR açmak için link: https://github.com/erencoskun11/spring_project/pull/new/$branch"
    }

    Run-Git("checkout main")
    Run-Git("pull origin main")
    $counter++
}

Write-Host ""
Write-Host "TAMAMLANDI: $(Get-Date)"
