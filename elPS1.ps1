#! Pegar en $PROFILE y cambiar alguna cosilla

# --- oh-my-posh: tema en local (se descarga solo si no existe) ---
$ompTema = "$HOME\zash.omp.json"
if (-not (Test-Path $ompTema)) {
    try {
        Invoke-WebRequest 'https://raw.githubusercontent.com/JanDeDobbeleer/oh-my-posh/main/themes/zash.omp.json' -OutFile $ompTema -ErrorAction Stop
    } catch {
        Write-Warning "No pude descargar el tema de oh-my-posh: $($_.Exception.Message)"
    }
}

if (Test-Path $ompTema) {
    oh-my-posh init pwsh --config $ompTema | Invoke-Expression
} else {
    oh-my-posh init pwsh | Invoke-Expression   # tema por defecto si falló la descarga
}

# --- Terminal-Icons: se carga la primera vez que usas ls ---
Remove-Item Alias:ls -Force -ErrorAction SilentlyContinue
function ls {
    Remove-Item Function:\ls -ErrorAction SilentlyContinue
    Set-Alias -Name ls -Value Get-ChildItem -Scope Global
    Import-Module Terminal-Icons
    Get-ChildItem @args
}

$global:Atajos = @{

  ad = "$HOME\Documents\2DAM\AccesoDatos"
  psp = "$HOME\Documents\2DAM\PSP"
  di = "$HOME\Documents\2DAM\DesarrolloInterfaces"
  dam = "$HOME\Documents\2DAM"
  g = "$HOME\Documents\gachamon"
  rl = "$HOME\Documents\rust_learn"

}

foreach ($k in $global:Atajos.Keys) {

  $ruta = $global:Atajos[$k]
  Set-Item "function:global:$k" { Set-Location $ruta }.GetNewClosure()
  
}

function c {
  param (
    [string]$destino = "."
  )
  if ($global:Atajos.ContainsKey($destino)) {
    $destino = $global:Atajos[$destino]
  }
  code $destino
  
}

Register-ArgumentCompleter -CommandName c -ParameterName destino -ScriptBlock {

  param($cmd, $param, $word) {
    $global:Atajos.Keys | Where-Object { $_ -like "$word" } | Sort-Object | ForEach-Object {

      [System.Management.Automation.CompletionResult]::new($_, $_, 'ParameterValue', $_)

    }
  }

} 

#! 'Remove-Item Alias:gc -Force' antes de implementar el comando para eliminar el alias de powershell de Get-Content
Remove-Item Alias:gc -Force -ErrorAction SilentlyContinue
function Confirmar-Gc {
    param([string]$Pregunta)
    $esc = [char]27
    $sel = 0   # 0 = Subir, 1 = Cancelar
    Write-Host "$esc[38;2;137;180;250m$Pregunta$esc[0m"
    [Console]::CursorVisible = $false
    try {
        while ($true) {
            if ($sel -eq 0) { $a = "$esc[48;2;166;227;161m$esc[38;2;30;30;46m  Subir  $esc[0m" }
            else            { $a = "$esc[48;2;49;50;68m$esc[38;2;205;214;244m  Subir  $esc[0m" }
            if ($sel -eq 1) { $b = "$esc[48;2;243;139;168m$esc[38;2;30;30;46m  Cancelar  $esc[0m" }
            else            { $b = "$esc[48;2;49;50;68m$esc[38;2;205;214;244m  Cancelar  $esc[0m" }
            Write-Host -NoNewline "`r$a $b"
            $k = [Console]::ReadKey($true)
            switch ($k.Key) {
                'LeftArrow'  { $sel = 0 }
                'RightArrow' { $sel = 1 }
                'Tab'        { $sel = 1 - $sel }
                'S'          { Write-Host; return $true }
                'C'          { Write-Host; return $false }
                'Escape'     { Write-Host; return $false }
                'Enter'      { Write-Host; return ($sel -eq 0) }
            }
        }
    } finally {
        [Console]::CursorVisible = $true
    }
}

function gc {
    param(
        [Parameter(ValueFromRemainingArguments = $true)]
        [string[]]$Argumentos
    )

    if (-not (Get-Command gum -ErrorAction SilentlyContinue)) {
        Write-Host "No encuentro gum. Instalalo con: winget install charmbracelet.gum" -ForegroundColor Red
        return
    }

    $fecha = Get-Date -Format 'dd\/MM\/yyyy'
    $flags = @($Argumentos | Where-Object { $_ -like '-*' -and $_ -notin @('-m', '--message') })
    $mensajes = @($Argumentos | Where-Object { $_ -notlike '-*' })

    git add -A
    if ($LASTEXITCODE -ne 0) { return }

    $msg = $null
    if ($flags -notcontains '--no-edit') {
        if (-not $mensajes) {
            # Carpeta -> abreviatura que usas en el commit (ajusta a tu gusto)
            $mapa = @{ PSP='PSP'; PMSM='PMSM'; DesarrolloInterfaces='DI'; AccesoDatos='AD' }
            $mensajes = @(git diff --cached --name-only |
                ForEach-Object { ($_ -split '/')[0] } |
                Sort-Object -Unique |
                Where-Object { $mapa.ContainsKey($_) } |
                ForEach-Object { $mapa[$_] })
        }
        if (-not $mensajes) { $mensajes = @('General') }
        $msg = "$fecha - $($mensajes -join ', ')"
    }

    git status --short
    $pregunta = if ($msg) { "Commit '$msg' y push?" } else { "Commit sin cambiar el mensaje y push?" }
    if (-not (Confirmar-Gc $pregunta)) {
        gum style --foreground "#f38ba8" --bold "✘ Cancelado: no se ha hecho commit ni push."
        return
    }    
    if ($msg) {
        gum spin --show-error --title "Haciendo commit..." -- git commit @flags -m $msg
    } else {
        gum spin --show-error --title "Haciendo commit..." -- git commit @flags
    }
    if ($LASTEXITCODE -ne 0) { return }

    if ($flags -contains '--amend') {
        gum spin --show-error --spinner minidot --title "Push forzado (with lease)..." -- git push --force-with-lease
    } else {
        gum spin --show-error --spinner meter --title "Haciendo pull..." -- git pull --rebase
        if ($LASTEXITCODE -ne 0) { return }
        gum spin --show-error --spinner minidot --title "Haciendo push..." -- git push
    }
    if ($LASTEXITCODE -ne 0) { return }

    $esc   = [char]27
    $azul  = "$esc[38;2;137;180;250m"
    $verde = "$esc[38;2;166;227;161m"
    $rojo  = "$esc[38;2;243;139;168m"
    $texto = "$esc[38;2;205;214;244m"

    $hash   = git show -s --format=%h HEAD
    $titulo = git show -s --format=%s HEAD
    $stat   = @(git show --shortstat --format= HEAD | Where-Object { $_ })

    $resumen = @("Hash: $hash  $azul$titulo$texto")
    $resumen += @($stat | ForEach-Object {
        $_ -replace '(\d+ insertions?\(\+\))', "$verde`$1$texto" -replace '(\d+ deletions?\(-\))', "$rojo`$1$texto"
    })

    gum style --no-strip-ansi --border double --border-foreground "#a6e3a1" --foreground "#cdd6f4" --bold --align center --padding "1 4" --margin "1 0" @resumen
}

# Ventana de confirmacion
$env:GUM_CONFIRM_PROMPT_FOREGROUND     = "#89b4fa"
$env:GUM_CONFIRM_SELECTED_BACKGROUND   = "#a6e3a1"
$env:GUM_CONFIRM_SELECTED_FOREGROUND   = "#1e1e2e"
$env:GUM_CONFIRM_UNSELECTED_BACKGROUND = "#313244"
$env:GUM_CONFIRM_UNSELECTED_FOREGROUND = "#cdd6f4"

# Animaciones
$env:GUM_SPIN_SPINNER_FOREGROUND = "#f5c2e7"
$env:GUM_SPIN_TITLE_FOREGROUND   = "#89b4fa"

function p { g && c . && pnpm dev }

function m { mvn @args }
function mcc { m clean compile }
function mjr { m javafx:run }
function mdt { m dependency:tree }
function mt { m test }
function mvd { m versions:display-dependency-updates }
function mvu { m versions:use-latest-releases "-DallowMayorUpdates=false" }
