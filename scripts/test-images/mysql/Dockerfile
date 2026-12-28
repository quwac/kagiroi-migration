FROM mysql:8.4.13.1@sha256:40cbe63f35f4ebcf8261d4bf3eceabce8a7d0043fef38b36315206a0c91a60ea

RUN rpm -e mysql-shell && rm /usr/local/bin/gosu

RUN set -eu; \
    arch="$(rpm --eval '%{_arch}')"; \
    for package in shadow-utils-4.9-17.el9_9.1 sqlite-libs-3.34.1-13.el9_9; do \
        curl -fsSL --retry 3 -o "/tmp/$package.rpm" \
            "https://yum.oracle.com/repo/OracleLinux/OL9/baseos/latest/$arch/getPackage/$package.$arch.rpm"; \
    done; \
    rpm --checksig /tmp/*.rpm; \
    rpm -U --define '_pkgverify_level all' /tmp/*.rpm; \
    rm /tmp/*.rpm

USER mysql
