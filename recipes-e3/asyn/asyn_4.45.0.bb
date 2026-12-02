SUMMARY = "EPICS module for driver and device support"
DESCRIPTION = "This is a general purpose facility for interfacing device specific code to low level drivers."
HOMEPAGE = "https://github.com/epics-modules/asyn"
LICENSE = "ASYN_LICENSE"
LIC_FILES_CHKSUM = "file://LICENSE;md5=9f42f43716fb1d5e8498617125cb3c21"

SRC_URI = "git://github.com/epics-modules/asyn.git;branch=master;protocol=https; \
           file://Makefile"

SRCREV = "d55786e0508b1f8244cfae943ebc5fffccfb7590"
PR = "r0"

inherit e3

E3_MODULE_NAME = "asyn"

DEPENDS += "readline libusb1 libtirpc"

do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile
}
