DEPENDS += "openssl-native util-linux-native"
DEPENDS += "gmp-native libmpc-native"

KERNEL_PROTOCOL ?= "https"
SRC_URI = "${KERNEL_URL};protocol=${KERNEL_PROTOCOL};branch=${KERNEL_BRANCH}"
SRCREV = "${KERNEL_REV}"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

PV = "${LINUX_VERSION}+git${SRCPV}"
