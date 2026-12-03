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
    param([string[]]$Asignaturas)
    $fecha = Get-Date -Format 'dd\/MM\/yyyy'

    git add -A

    if (-not $Asignaturas) {
        # Carpeta -> abreviatura que usas en el commit (ajusta a tu gusto)
        $mapa = @{ PSP='PSP'; PMSM='PMSM'; DesarrolloInterfaces='DI'; AccesoDatos='AD' }
        $Asignaturas = git diff --cached --name-only |
            ForEach-Object { ($_ -split '/')[0] } |
            Sort-Object -Unique |
            Where-Object { $mapa.ContainsKey($_) } |
            ForEach-Object { $mapa[$_] }
    }

    if (-not $Asignaturas) { $Asignaturas = @('General') }

    git commit -m "$fecha - $($Asignaturas -join ', ')"
    if ($LASTEXITCODE -ne 0) { return }

    git pull --rebase
    if ($LASTEXITCODE -ne 0) { return }

    git push
}

function p { g && c . && pnpm dev }

function m { mvn @args }
function mcc { m clean compile }
function mjr { m javafx:run }
function mdt { m dependency:tree }
function mt { m test }
function mvd { m versions:display-dependency-updates }
function mvu { m versions:use-latest-releases "-DallowMayorUpdates=false" }
