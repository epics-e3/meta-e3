SUMMARY = "EPICS module for saving and restoring PVXS dynamic PVs"
DESCRIPTION = "EPICS module for saving and restoring PVXS dynamic PVs"
HOMEPAGE = "https://gitlab.esss.lu.se/epics-modules/pvxsave"
LICENSE = "GPL-3.0-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ff3103b5db8ba4e2c66c511b7a73e407"

SRC_URI = "git://gitlab.esss.lu.se/epics-modules/pvxsave.git;branch=develop;protocol=https; \
           file://Makefile \
           file://iocsh/pvxsaveConfigure.iocsh"

SRCREV = "acda44f11a2601e3c06650469ef33f59280665ed"
PR = "r0"

inherit e3

E3_MODULE_NAME = "pvxsave"

DEPENDS += "pvxs"

do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile
    cp -r ${UNPACKDIR}/iocsh ${S}/.
}
