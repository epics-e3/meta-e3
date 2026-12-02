SUMMARY = "Real-Time Utilities for EPICS IOCs on Multi-Core Linux"
DESCRIPTION = "The EPICS Multi-Core Utilities library contains tools that allow tweaking of real-time parameters for EPICS IOC threads running on multi-core processors under the Linux operating system."
HOMEPAGE = "https://github.com/epics-modules/mcoreutils"
LICENSE = "MCOREUTILS_LICENSE"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2eeea17a15fc6ba8501fdcec09b854dc"

SRC_URI = "git://github.com/epics-modules/mcoreutils.git;branch=main;protocol=https; \
           file://Makefile"

SRCREV = "8990b59f180552fbf33697be04190381f3075643"
PR = "r0"

inherit e3

E3_MODULE_NAME = "mcoreutils"

do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile
}
