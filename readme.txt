JWT Secret : 

$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$bytes = New-Object byte[] 32
$rng.GetBytes($bytes)
[Convert]::ToBase64String($bytes)
$rng.Dispose()
then copy the code , add environment variable in eclipse to that application run 
JWT_SECRET 

----------



Useful commands

ng build
ng serve --open
ng new component folder/component-name

mvn clean
mvn clean install

