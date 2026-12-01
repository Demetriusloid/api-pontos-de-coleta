$ErrorActionPreference = 'Stop'

$securePassword = Read-Host 'Senha do MySQL para o usuario root' -AsSecureString
if ($securePassword.Length -eq 0) {
    throw 'A senha nao pode ficar vazia.'
}
$passwordPointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)
$previousDbUsername = $env:DB_USERNAME
$previousDbPassword = $env:DB_PASSWORD
$locationPushed = $false

try {
    $env:DB_USERNAME = 'root'
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($passwordPointer)
    Push-Location $PSScriptRoot
    $locationPushed = $true

    if (Test-Path '.\mvnw.cmd') {
        & '.\mvnw.cmd' spring-boot:run
    } else {
        $maven = Get-Command 'mvn.cmd' -ErrorAction SilentlyContinue
        if (-not $maven) {
            $wrapperCache = Join-Path $env:USERPROFILE '.m2\wrapper\dists'
            $maven = Get-ChildItem $wrapperCache -Filter 'mvn.cmd' -Recurse -ErrorAction SilentlyContinue |
                Select-Object -First 1
        }
        if (-not $maven) {
            throw 'Maven nao foi encontrado. Instale o Maven ou abra o projeto pelo IntelliJ IDEA.'
        }
        $mavenCommand = if ($maven.Source) { $maven.Source } else { $maven.FullName }
        & $mavenCommand spring-boot:run
    }

    if ($LASTEXITCODE -ne 0) {
        throw "Maven encerrou com codigo $LASTEXITCODE. Confira a senha e o servico MySQL."
    }
} finally {
    if ($locationPushed) {
        Pop-Location
    }
    if ($null -eq $previousDbUsername) { Remove-Item Env:DB_USERNAME -ErrorAction SilentlyContinue } else { $env:DB_USERNAME = $previousDbUsername }
    if ($null -eq $previousDbPassword) { Remove-Item Env:DB_PASSWORD -ErrorAction SilentlyContinue } else { $env:DB_PASSWORD = $previousDbPassword }
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($passwordPointer)
    Remove-Variable securePassword -ErrorAction SilentlyContinue
}
