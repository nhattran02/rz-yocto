require recipes-kernel/linux-libc-headers/linux-libc-headers.inc

KERNEL_URL = "git://git@gitlab.com/linux820939/linux-cip.git"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

python __anonymous() {
    pk = d.getVar("PREFERRED_PROVIDER_virtual/kernel") or ""
    if pk.endswith("-rt"):
        d.appendVar("OVERRIDES", ":rt")
}

# default: non-RT
KERNEL_BRANCH ?= "rz-7.4"
KERNEL_REV ?= "87b69755cfd30f028f8f8822a7f1ea88036f7d88"
KERNEL_BRANCH:rzg3l-family = "rz-7.4"
KERNEL_REV:rzg3l-family = "87b69755cfd30f028f8f8822a7f1ea88036f7d88"

BRANCH = "${KERNEL_BRANCH}"
SRCREV = "${KERNEL_REV}"

SRC_PROTOCOL ?= "ssh"
SRC_URI = "${KERNEL_URL};branch=${BRANCH};protocol=${SRC_PROTOCOL}"

FILESEXTRAPATHS:prepend := "${THISDIR}/../linux/files:"

S = "${WORKDIR}/git"
