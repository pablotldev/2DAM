#! Pegar en $PROFILE y cambiar alguna cosilla

oh-my-posh init pwsh --config 'https://raw.githubusercontent.com/JanDeDobbeleer/oh-my-posh/main/themes/zash.omp.json' | Invoke-Expression
Import-Module -Name Terminal-Icons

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

#! HACER 'Remove-Item Alias:gc -Force' antes de implementar el comando
Remove-Item Alias:gc -Force -ErrorAction SilentlyContinue
function gc {
    param(
        [Parameter(ValueFromRemainingArguments = $true)]
        [string[]]$Argumentos
    )

    $fecha = Get-Date -Format 'dd\/MM\/yyyy'
    $flags = @($Argumentos | Where-Object { $_ -like '-*' -and $_ -notin @('-m', '--message') })
    $mensajes = @($Argumentos | Where-Object { $_ -notlike '-*' })

    if (-not (Get-Command gum -ErrorAction SilentlyContinue)) {
        Write-Host "No encuentro gum. Instalalo con: winget install charmbracelet.gum" -ForegroundColor Red
        return
    }

    git add -A

    if ($flags -contains '--no-edit') {
        git commit @flags
    } else {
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

        git commit @flags -m "$fecha - $($mensajes -join ', ')"
    }

    if ($LASTEXITCODE -ne 0) { return }

    if ($flags -contains '--amend') {
        git push --force-with-lease
    } else {
        git pull --rebase
        if ($LASTEXITCODE -ne 0) { return }
        git push
    }
}

function p { g && c . && pnpm dev }

function m { mvn @args }
function mcc { m clean compile }
function mjr { m javafx:run }
function mdt { m dependency:tree }
function mt { m test }
function mvd { m versions:display-dependency-updates }
function mvu { m versions:use-latest-releases "-DallowMayorUpdates=false" }
