#!/bin/sh
set -eu
versao=3.9.9
pasta="${HOME}/.m2/wrapper/dists/apache-maven-${versao}"
if [ ! -x "$pasta/bin/mvn" ]; then
    temporario=$(mktemp -d)
    trap 'rm -rf "$temporario"' EXIT
    url="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$versao/apache-maven-$versao-bin.tar.gz"
    curl -fsSL "$url" -o "$temporario/maven.tar.gz"
    hash=$(curl -fsSL "$url.sha512")
    printf '%s  %s\n' "$hash" "$temporario/maven.tar.gz" | sha512sum -c -
    mkdir -p "$(dirname "$pasta")"
    tar -xzf "$temporario/maven.tar.gz" -C "$(dirname "$pasta")"
fi
exec "$pasta/bin/mvn" "$@"
