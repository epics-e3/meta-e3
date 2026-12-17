SUMMARY = "APS BCDA synApps module: autosave"
DESCRIPTION = "Autosave automatically saves the values of EPICS process variables (PVs) to files on a server and restores those values when the IOC is rebooted."
HOMEPAGE = "https://github.com/epics-modules/autosave"
LICENSE = "AUTOSAVE_LICENSE"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a2c259c010f2152379d7769be894bf4a"

SRC_URI = "git://github.com/epics-modules/autosave.git;branch=master;protocol=https; \
           file://001-disable-extra-save-sets.p0.patch;striplevel=0 \
           file://E3-2181-Deprecate-configMenu.patch \
           file://adjust_record_names.p1.patch \
           file://Makefile \
           file://iocsh/autosave.iocsh \
           file://template/save_restorePassX.substitutions \
           file://template/save_restorePassX.template \
           file://template/save_restoreStatus.db"

SRCREV = "03b94f803be4e1844699a9c56562c96406242591"
PR = "r0"

inherit e3

E3_MODULE_NAME = "autosave"


do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile

    cp -r ${UNPACKDIR}/iocsh ${S}/.
    cp -r ${UNPACKDIR}/template ${S}/. 
}
