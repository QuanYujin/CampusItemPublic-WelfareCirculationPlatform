#!/bin/bash
set -e

echo "Setting character set to utf8mb4..."
mysql -uroot -p"$MYSQL_ROOT_PASSWORD" -e "SET NAMES utf8mb4;"

echo "Creating database and tables..."
mysql -uroot -p"$MYSQL_ROOT_PASSWORD" --default-character-set=utf8mb4 < /docker-entrypoint-initdb.d/campus_share.sql

echo "Initialization complete"