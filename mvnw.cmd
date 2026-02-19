@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Apache Maven Wrapper startup batch script, version 3.3.2
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_DRIVE__=%~d0
@SET __MVNW_PATH__=%~p0

@SET __MVNW_PROJECT_BASEDIR__=%__MVNW_DRIVE__%\%__MVNW_PATH__%
@IF NOT "%__MVNW_BATCH_ECHO__%"=="" ECHO %__MVNW_PROJECT_BASEDIR__%

@SET __MVNW_WRAPPER_DIR__=%__MVNW_PROJECT_BASEDIR__%\.mvn\wrapper
@SET __MVNW_WRAPPER_JAR__=%__MVNW_WRAPPER_DIR__%\maven-wrapper.jar
@SET __MVNW_WRAPPER_PROPS__=%__MVNW_WRAPPER_DIR__%\maven-wrapper.properties

@IF EXIST "%JAVA_HOME%\bin\java.exe" (
  @SET __MVNW_JAVA__=%JAVA_HOME%\bin\java.exe
) ELSE (
  @SET __MVNW_JAVA__=java
)

@SET __MVNW_VERBOSE__=false
@IF "%MVNW_VERBOSE%"=="true" SET __MVNW_VERBOSE__=true

@IF "%__MVNW_VERBOSE__%"=="true" (
  ECHO Checking Maven distribution...
)

@FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%__MVNW_WRAPPER_PROPS__%") DO (
  @IF "%%A"=="distributionUrl" SET __MVNW_DISTRIBUTION_URL__=%%B
)

@IF "%__MVNW_DISTRIBUTION_URL__%"=="" (
  ECHO ERROR: No distributionUrl defined in maven-wrapper.properties
  GOTO error
)

@REM Compute Maven home from MAVEN_USER_HOME or user home
@SET __MVNW_USER_HOME__=%USERPROFILE%
@IF NOT "%MAVEN_USER_HOME%"=="" SET __MVNW_USER_HOME__=%MAVEN_USER_HOME%
@SET __MVNW_MAVEN_WRAPPER_HOME__=%__MVNW_USER_HOME__%\.m2\wrapper

@FOR %%F IN ("%__MVNW_DISTRIBUTION_URL__%") DO SET __MVNW_DIST_FILENAME__=%%~nxF
@SET __MVNW_DIST_NAME__=%__MVNW_DIST_FILENAME__:~0,-4%
@SET __MVNW_MAVEN_HOME__=%__MVNW_MAVEN_WRAPPER_HOME__%\dists\%__MVNW_DIST_NAME__%

@IF EXIST "%__MVNW_MAVEN_HOME__%\bin\mvn.cmd" GOTO run_maven

@REM Download Maven distribution
@IF "%__MVNW_VERBOSE__%"=="true" ECHO Downloading Maven from %__MVNW_DISTRIBUTION_URL__%
@IF NOT EXIST "%__MVNW_MAVEN_WRAPPER_HOME__%\dists" MKDIR "%__MVNW_MAVEN_WRAPPER_HOME__%\dists"

@powershell -Command ^
  "$url = '%__MVNW_DISTRIBUTION_URL__%'; " ^
  "$output = '%__MVNW_MAVEN_WRAPPER_HOME__%\dists\%__MVNW_DIST_FILENAME__%'; " ^
  "if (-not (Test-Path (Split-Path $output))) { New-Item -ItemType Directory -Path (Split-Path $output) | Out-Null }; " ^
  "Write-Host 'Downloading Apache Maven %__MVNW_DIST_NAME__%...'; " ^
  "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; " ^
  "Invoke-WebRequest -Uri $url -OutFile $output; " ^
  "Write-Host 'Extracting...'; " ^
  "Expand-Archive -Path $output -DestinationPath '%__MVNW_MAVEN_WRAPPER_HOME__%\dists' -Force; " ^
  "Write-Host 'Done.'"

@IF ERRORLEVEL 1 (
  ECHO ERROR: Failed to download Maven distribution.
  GOTO error
)

:run_maven
@SET MAVEN_HOME=%__MVNW_MAVEN_HOME__%
@SET __MVNW_CMD__="%__MVNW_MAVEN_HOME__%\bin\mvn.cmd"
@IF "%__MVNW_VERBOSE__%"=="true" ECHO Using Maven at: %__MVNW_MAVEN_HOME__%

%__MVNW_CMD__% %*
IF ERRORLEVEL 1 GOTO error
GOTO end

:error
SET __MVNW_ERROR__=1

:end
@IF "%__MVNW_ERROR__%"=="1" EXIT /B 1
