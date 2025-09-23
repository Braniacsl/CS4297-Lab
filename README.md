# CS4297 - Semester Lab Project

## Overview

This repository contains the source code and dev environment for the CS4297 lab. The project is a spring boot application that serves as a foundation for future lab assignments. It includes a simple API with endpoints for basic interaction and database persistence.

The entire development environment is containerized using Docker Compose, ensuring a consistent and reproducible setup across different machines. This encapsulation includes an integrated development environment (IntelliJ IDEA), API testing tools (Postman), a relational database (MySQL), and all necessary build and runtime tools.
Features

The development environment is pre-configured with the following technologies and tools:

    Application Framework: Spring Boot 3

    Language: Java 17

    Build Tool: Apache Maven

    Database: MySQL 8.0

    Testing:

        JUnit 5

        Mockito

    Code Coverage: JaCoCo

    Development Tools:

        IntelliJ IDEA Community Edition

        Postman

    Containerization: Docker / Podman with Docker Compose

Getting Started

To run this project, you will need a host machine with a container engine and a tool for forwarding GUI applications from the containers. Below are platform-specific instructions.
Prerequisites & Setup for Windows

For Windows users, the recommended setup involves using Windows Subsystem for Linux (WSL 2) to run the container environment and an X Server to display the GUI applications.

1. Enable WSL 2

If you do not have WSL installed, open PowerShell as an Administrator and run:

wsl --install

This command will install the default Ubuntu distribution. It is recommended to restart your machine after the installation is complete.

2. Install Docker Desktop

Download and install Docker Desktop for Windows. It integrates seamlessly with WSL 2 and will manage your containers.

    Download Docker Desktop

During setup, ensure you select the option to use the WSL 2 based engine.

3. Install and Configure VcXsrv (X Server)

To display GUI applications (like IntelliJ and Postman) from the container, you need an X Server on Windows.

    Download VcXsrv

After installation, configure VcXsrv for use with WSL 2:

    Launch VcXsrv.

    In the "Display settings" window, choose "Multiple windows" and set the Display number to 0.

    In the "Client startup" window, select "Start no client".

    In the "Extra settings" window, check "Disable access control".

    Save the configuration for easy access later.

4. Configure the WSL Environment

Open your WSL terminal (e.g., Ubuntu) to install the necessary command-line tools and configure the display settings.

a. Install Git and SSH Client
Run the following command to install tools for version control and secure connections:

sudo apt update && sudo apt install git openssh-client

b. Configure the DISPLAY variable
Add the following line to your shell's startup file (~/.bashrc for bash) to allow GUI applications to be displayed through VcXsrv.

echo "export DISPLAY=$(cat /etc/resolv.conf | grep nameserver | awk '{print $2}'):0" >> ~/.bashrc
source ~/.bashrc

5. Clone and Run

   Open a WSL terminal.

   Clone the repository: git clone <your-repo-url>

   Navigate into the project directory: cd <project-directory>

   Run the environment:

   docker compose up --build -d

Prerequisites & Setup for Nix / Linux

For NixOS or other Linux distributions, the setup is more direct.

1. Enter a Nix Shell

A nix-shell can provide all the necessary dependencies (podman, podman-compose, and xorg.xhost). Navigate to your project directory and run:

nix-shell -p podman podman-compose xorg.xhost

2. Authorize GUI Forwarding

Before starting the container, you must grant it permission to connect to your host's display server. Run this command from a separate terminal (or before entering the nix-shell):

xhost +local:

3. Clone and Run

   If you haven't already, clone the repository: git clone <your-repo-url>

   Navigate into the project directory: cd <project-directory>

   Inside the nix-shell, run the environment:

   podman-compose up --build -d

Usage

Once the environment is running, you can interact with it as follows.

1. Access the Development Container

Open a shell inside the main development container to run commands.

    For Docker: docker exec -it lab-dev-env bash

    For Podman: podman exec -it lab-dev-env bash

2. Launch GUI Applications

From inside the container's shell, you can launch the pre-installed tools.

    IntelliJ IDEA: idea

    Postman: postman

3. Running the Spring Boot Application

From inside the container's shell, use Maven to run the application. The server will start on port 8080.

mvn spring-boot:run

4. Running Tests and Code Coverage

To run the JUnit 5 tests and generate a JaCoCo code coverage report, run the verify lifecycle phase from inside the container.

mvn verify
