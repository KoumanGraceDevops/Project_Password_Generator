#!/bin/bash

password=$1

# Analyse du mot de passe avec CrackLib
echo "$password" | cracklib-check