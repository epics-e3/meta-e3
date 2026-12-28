inherit epics-module
DEPENDS += "require3"

# This is a conviniance, as every module will install these files.
FILES:${PN} += "/epics-modules/${E3_MODULE_NAME}"
# Needed for modules that have custom RULES to share with other modules, like
# RULES_SNCSEQ from sequencer. driver.makefile includes the cfg/CONFIG* and
# cfg/RULES* files of the modules it finds in the sysroot, but /epics-modules is
# not staged there by default. The dbd and db files are shared the same way.
SYSROOT_DIRS += "/epics-modules/${E3_MODULE_NAME}"
# require loads module libraries by their unversioned name.
FILES:${PN} += "${libdir}/*.so"
FILES:${PN}-dev:remove = "${libdir}/lib*.so"

# EPICS version is needed for require in a environment variable.
# The yocto build environment does not work as the conda environment,
# so we need to create the variables here.
def _epics_base_version(d):
    import os
    f = os.path.join(d.getVar('STAGING_DIR_HOST'), 'epics', 'EPICS_BASE_VERSION')
    return open(f).read().strip() if os.path.exists(f) else ''

EPICS_BASE_VERSION = "${@_epics_base_version(d)}"
export EPICS_BASE_VERSION

EPICS_MODULES = "${STAGING_DIR_HOST}/epics-modules"
export EPICS_MODULES
E3_REQUIRE_LOCATION = "${EPICS_MODULES}/require3"
export E3_REQUIRE_LOCATION
E3_REQUIRE_TOOLS = "${E3_REQUIRE_LOCATION}/share"
export E3_REQUIRE_TOOLS

# SNL compiler used by the rules of the sequencer module (RULES_SNCSEQ). Modules
# with SNL code need DEPENDS += "sequencer sequencer-native".
SNC = "${STAGING_BINDIR_NATIVE}/snc"
export SNC

EPICS_TARGET_ARCH = "${@_epics_arch(d.getVar('TARGET_ARCH'))}"

do_compile() {
    # This is kind of a workaround, EPICS configuration system was troublesome to define
    # specific variables. Doing it here will ensure they are not overwritten later.
    make ${PARALLEL_MAKE} SYSROOT=${STAGING_DIR_HOST} \
        DEBUG_PREFIX_MAP="${DEBUG_PREFIX_MAP}" \
        BUILD_ARCHS=${EPICS_TARGET_ARCH} \
        E3_REQUIRE_TOOLS="${E3_REQUIRE_TOOLS}" \
        EPICS_MODULES="${EPICS_MODULES}" \
        MODULE=${E3_MODULE_NAME} \
        LIBVERSION=${PV}
}

do_install() {
    # The install target can still build objects that were not built by
    # do_compile (e.g. BINS, which driver.makefile only pulls in as install
    # prerequisites), so pass DEBUG_PREFIX_MAP here as well. Otherwise those
    # objects carry TMPDIR paths in their debug info (buildpaths QA).
    make SYSROOT=${STAGING_DIR_HOST} \
        DEBUG_PREFIX_MAP="${DEBUG_PREFIX_MAP}" \
        BUILD_ARCHS=${EPICS_TARGET_ARCH} \
        E3_REQUIRE_TOOLS="${E3_REQUIRE_TOOLS}" \
        INSTALL_PREFIX="${D}" \
        MODULE=${E3_MODULE_NAME} \
        LIBVERSION=${PV} \
        install

    # driver.makefile installs to ${INSTALL_PREFIX}/bin, /lib and /include. Move
    # them to the standard directories (usrmerge QA; /lib is also not on the
    # library search path of 64-bit machines).
    if [ -d ${D}/bin ]; then
        install -d ${D}${bindir}
        mv ${D}/bin/* ${D}${bindir}/
        rmdir ${D}/bin
    fi
    if [ -d ${D}/lib ]; then
        install -d ${D}${libdir}
        mv ${D}/lib/* ${D}${libdir}/
        rmdir ${D}/lib
    fi
    if [ -d ${D}/include ]; then
        install -d ${D}${includedir}
        mv ${D}/include/* ${D}${includedir}/
        rmdir ${D}/include
    fi

    epics_set_rpath ${D}${bindir} /epics/lib/${EPICS_TARGET_ARCH}:${libdir}
    epics_set_rpath ${D}${libdir} /epics/lib/${EPICS_TARGET_ARCH}:${libdir}
}
