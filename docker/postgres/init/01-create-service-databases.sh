#!/bin/bash
# Runs only once: when Postgres starts with an EMPTY volume.
set -e

create_service_db() {
  psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname postgres \
       -v svc_user="$1" -v svc_db="$1_db" -v svc_password="$2" <<'SQL'
CREATE USER :"svc_user" WITH PASSWORD :'svc_password';
CREATE DATABASE :"svc_db" OWNER :"svc_user";
-- By default every user may connect to every database. Remove that.
REVOKE CONNECT ON DATABASE :"svc_db" FROM PUBLIC;
SQL
}

create_service_db account "$ACCOUNT_DB_PASSWORD"
create_service_db payment "$PAYMENT_DB_PASSWORD"
create_service_db ledger  "$LEDGER_DB_PASSWORD"
