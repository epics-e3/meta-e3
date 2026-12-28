SUMMARY = "EPICS State Notation Language compiler for the build machine"
DESCRIPTION = "The snc compiler, which translates SNL code to C, and the lemon \
parser generator used to build it."

require sequencer.inc

# re2c generates the lexer of snc, which links with libCom.
DEPENDS += "epics-base-native re2c-native"

SRC_URI += "file://native.mk"
PR = "r0"

# Neither EPICS base nor require is installed as a build system in the native
# sysroot, so the e3 class can't be used. The tools need nothing else from them.
inherit_defer native

B = "${WORKDIR}/build"

EXTRA_OEMAKE = "-f ${UNPACKDIR}/native.mk SRC=${S}/src SEQ_VER=${PV} \
                EPICS_INCLUDE=${STAGING_INCDIR_NATIVE}/epics"

do_compile() {
    oe_runmake
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/lemon ${B}/snc ${D}${bindir}/
}
