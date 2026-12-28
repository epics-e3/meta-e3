SUMMARY = "Implements downsampling algorithms for displaying on OPIs."
DESCRIPTION = "Implements downsampling algorithms for displaying on OPIs."
HOMEPAGE = "https://gitlab.esss.lu.se/epics-modules/displayform"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=37ab79243d1c08f0f0610f0bfe78d49b"

SRC_URI = "git://gitlab.esss.lu.se/epics-modules/displayform.git;branch=main;protocol=https; \
           file://Makefile"

SRCREV = "dd26fe8efd2413ce55678dca8dc691e4b78c8f9f"
PR = "r0"

inherit e3

E3_MODULE_NAME = "displayform"

DEPENDS += "pvxs"

do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile
}
