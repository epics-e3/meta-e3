SUMMARY = "EPICS State Notation Language compiler and runtime sequencer"
DESCRIPTION = "EPICS State Notation Language compiler and runtime sequencer"

require sequencer.inc

SRC_URI += "file://update_sequencer_rules.p0.patch;striplevel=0 \
            file://pv_time_get_current_double_return_type.p0.patch;striplevel=0 \
            file://Makefile \
            file://configure/CONFIG_SNCSEQ"

PR = "r0"

inherit e3

E3_MODULE_NAME = "sequencer"

# lemon (from sequencer-native) and re2c generate the parser and lexer of the
# snc that is installed on the target.
DEPENDS += "re2c-native sequencer-native"

# On reconfigure "make clean" runs with the upstream Makefile, which needs an
# EPICS base in the home directory of the upstream author.
CLEANBROKEN = "1"

do_configure:append() {
    cp ${UNPACKDIR}/Makefile ${S}/Makefile
    cp -r ${UNPACKDIR}/configure ${S}/.
}
