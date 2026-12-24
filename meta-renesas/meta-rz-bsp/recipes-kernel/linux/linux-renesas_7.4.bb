DESCRIPTION = "Linux kernel from the mainline v7.4"

require recipes-kernel/linux/linux-yocto.inc
require linux-renesas.inc

do_kernel_configcheck[noexec] = "1"

LINUX_VERSION ?= "rz-7.4"
LINUX_VERSION:rzg3l-family = "rz-7.4"
KBUILD_DEFCONFIG ?= "defconfig"
KCONFIG_MODE ?= "alldefconfig"

KERNEL_URL = "git://git@gitlab.com/linux820939/linux-cip.git"
KERNEL_PROTOCOL = "ssh"

KERNEL_BRANCH ?= "rz-7.4"
KERNEL_REV ?= "87b69755cfd30f028f8f8822a7f1ea88036f7d88"
KERNEL_BRANCH:rzg3l-family = "rz-7.4"
KERNEL_REV:rzg3l-family = "87b69755cfd30f028f8f8822a7f1ea88036f7d88"

SRC_URI:append = " file://uas.cfg"