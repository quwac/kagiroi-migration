FROM mysql:8.4.13.1@sha256:40cbe63f35f4ebcf8261d4bf3eceabce8a7d0043fef38b36315206a0c91a60ea

RUN rpm -e mysql-shell && rm /usr/local/bin/gosu

USER mysql
