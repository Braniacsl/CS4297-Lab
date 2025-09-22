# CS4297 Lab 
## Overview

This repository contains the source code and a dev environment for the CS4297 lab. The project is a spring boot server aimed at being a foundation for future labs. It includes a simple API with endpoints for basic interaction and database persistence.

The entire dev environment is containerized using docker compose, ensuring a consistent and reproducible setup across different machines. This includes a environment (idea community), API testing tools (postman), a mysql db, and all necessary build and runtime tools.

## Features

The development environment is pre-configured with the following technologies and tools:

    - Spring Boot 3

    - Java 17

    - Apache Maven

    - MySQL 8.0

    - JUnit 5

    - Mockito

    - Jacoco

    - IntelliJ IDEA Community Edition

    - Postman

    - Docker / Podman

## Getting Started

To run this project, you will need a container engine and a tool for forwarding GUI applications from the containers. Below are platform-specific instructions.
### Prerequisites & Setup for Windows

For Windows users, the recommended setup involves using Windows Subsystem for Linux (wsl 2) to run the container environment and an X Server to display the GUI applications.

1. Enable WSL 2

  If you do not have wsl installed, open powershell as an administrator and run:
  ```
  wsl --install
  ```
  This command will install the default ubuntu distribution. It is recommended to restart your machine after the installation is complete.

2. Install Docker Desktop

  Download and install docker desktop for windows. It integrates with wsl 2 and will manage your containers.

    [Download Docker Desktop](https://www.docker.com/products/docker-desktop/)

  During setup, ensure you select the option to use the wsl 2 based engine.

3. Install and Configure VcXsrv (X Server)

  To display GUI applications (like intellij and postman) from the container, you need an x server on windows.

    [Download VcXsrv](https://vcxsrv.com/)

4. Configure the WSL Environment

  Open your wsl terminal to install the necessary command-line tools and configure the display settings.

  a. Install Git and SSH Client
    Run the following command to install tools for version control and secure connections:
    ```
    sudo apt update && sudo apt install git openssh-client unzip
    ```
  b. Configure the DISPLAY variable
    Add the following line to your shell's startup file (~/.bashrc) to allow GUI applications to be displayed through VcXsrv.
    ```
    echo "export DISPLAY=$(cat /etc/resolv.conf | grep nameserver | awk '{print $2}'):0" >> ~/.bashrc
    source ~/.bashrc
    ```

5. Clone and Run

    Open a WSL terminal.

    Clone the repository: ` wget https://github.com/Braniacsl/CS4297-Lab/archive/refs/heads/main.zip `

    Unzip the project: ` unzip main.zip `

    Navigate into the project directory: ` cd CS4297-Lab-main `

    Run the environment:  `  docker compose up --build -d  `

### Prerequisites & Setup for Nix / Linux

For NixOS or other Linux distributions, the setup is more direct.

1. Enter a Nix Shell

  A nix-shell can provide all the necessary dependencies (podman, podman-compose, and xorg.xhost). Navigate to your project directory and run:

  ` nix-shell -p podman podman-compose xorg.xhost `

2. Authorize GUI Forwarding

  Before starting the container, you must grant it permission to connect to your host's display server. Run this command from a separate terminal (or before entering the nix-shell):

  ` xhost +local: `

3. Clone and Run

    If you haven't already, clone the repository: ` wget https://github.com/Braniacsl/CS4297-Lab/archive/refs/heads/main.zip `

    Unzip it: `unzip main.zip `

    Navigate into the project directory: ` cd CS4297-Lab-main `

    Inside the nix-shell, run the environment:
    ```
    podman-compose up --build -d
    ```
## Usage

Once the environment is running, you can interact with it as follows.

1. Access the Development Container

Open a shell inside the main development container to run commands.

For Docker: ` docker exec -it lab-dev-env bash `

For Podman: ` podman exec -it lab-dev-env bash `

2. Launch GUI Applications

From inside the container's shell, you can launch the pre-installed tools with ` idea ` or ` podman `

3. Running the Spring Boot Application

    From inside the container's shell, use Maven to run the application. The server will start on port 8080.
    ```
    mvn spring-boot:run
    ```
4. Running Tests and Code Coverage

    To run the JUnit 5 tests and generate a Jacoco code coverage report, run the verify lifecycle phase from inside the container.
    
    mvn verify
    
    The coverage report will be available at ` target/site/jacoco/index.html `.

## API Endpoints

The application exposes the following endpoints.

| Method | Path             | Description                                     | Request Body Example              |
|--------|------------------|-------------------------------------------------|-----------------------------------|
| `GET`  | `/hello`         | Returns a simple "Hello World" string.          | (None)                            |
| `POST` | `/messages`      | Creates and saves a new message to the database.| `{"content": "This is a message"}` |
