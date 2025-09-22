
FROM docker.io/library/ubuntu:22.04

ARG DEBIAN_FRONTEND=noninteractive

ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=$MAVEN_HOME/bin:$PATH

RUN apt-get update && \
    apt-get install -y --no-install-recommends \
    software-properties-common \
    wget \
    unzip \
    ca-certificates \
    vim \
    git \
    openssh-client \
    mysql-client \
    libsecret-1-0 \
    openjdk-17-jdk \
    maven \
    x11-apps \
    libxtst6 \
    libxrender1 \
    libxi6 \
    libfreetype6 \
    libnss3 \
    libxss1 \
    libasound2 \
    libatk-bridge2.0-0 \
    libgtk-3-0 \
    libgbm1 \
    libxext6 \
    libxrender1 \
    libxtst6 \
    libxi6 \
    libfontconfig1 && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

ARG IDEA_VERSION=2024.1.4
ARG IDEA_BUILD=241.18034.62
RUN wget -q "https://download.jetbrains.com/idea/ideaIC-${IDEA_VERSION}.tar.gz" -O /tmp/idea.tar.gz && \
    mkdir -p /opt/idea && \
    tar -xzf /tmp/idea.tar.gz -C /opt/idea --strip-components=1 && \
    rm /tmp/idea.tar.gz
RUN ln -s /opt/idea/bin/idea.sh /usr/local/bin/idea

ARG POSTMAN_VERSION=10.24.26
RUN wget -q "https://dl.pstmn.io/download/version/${POSTMAN_VERSION}/linux64" -O /tmp/postman.tar.gz && \
    mkdir -p /opt/postman && \
    tar -xzf /tmp/postman.tar.gz -C /opt/postman --strip-components=1 && \
    rm /tmp/postman.tar.gz
RUN ln -s /opt/postman/Postman /usr/local/bin/postman

RUN echo 'alias idea="idea > /dev/null 2>&1 &"' >> ~/.bashrc
RUN echo 'alias postman="postman > /dev/null 2>&1 &"' >> ~/.bashrc

RUN mkdir -p /root/.ssh && chmod 700 /root/.ssh

WORKDIR /cs4297-lab-dev

CMD ["tail", "-f", "/dev/null"]
