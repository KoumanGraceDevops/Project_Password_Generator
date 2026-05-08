FROM ubuntu:22.04

# Installer CrackLib
RUN apt-get update && apt-get install -y cracklib-runtime

# Dossier de travail
WORKDIR /app

# Copier le script dans le conteneur
COPY check_password.sh .

# Rendre le script exécutable
RUN chmod +x check_password.sh

# Commande par défaut
ENTRYPOINT ["./check_password.sh"]