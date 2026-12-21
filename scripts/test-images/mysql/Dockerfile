FROM mysql:8.4.13@sha256:2eefa37102820b382a2655dd5f0d3c237dc9e7101881cf8606f0552b134676ac

RUN rpm -e mysql-shell && rm /usr/local/bin/gosu

# Install signed BaseOS security fixes without pulling newer, unreviewed packages.
RUN set -eu; \
    arch="$(rpm --eval '%{_arch}')"; \
    for package in \
        glibc-2.34-290.0.1.el9_9.3 \
        glibc-common-2.34-290.0.1.el9_9.3 \
        glibc-minimal-langpack-2.34-290.0.1.el9_9.3 \
        libxml2-2.9.13-18.el9_9.2; do \
        curl -fsSL --retry 3 -o "/tmp/$package.rpm" \
            "https://yum.oracle.com/repo/OracleLinux/OL9/baseos/latest/$arch/getPackage/$package.$arch.rpm"; \
    done; \
    rpm --checksig /tmp/*.rpm; \
    rpm -U /tmp/*.rpm; \
    rm /tmp/*.rpm
USER mysql
