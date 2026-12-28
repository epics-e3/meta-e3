include $(E3_REQUIRE_TOOLS)/driver.makefile

USR_CPPFLAGS += -DUSE_TYPED_RSET

SEQ_VER=$(LIBVERSION)

SEQUENCER      :=src
SEQUENCERPV    :=$(SEQUENCER)/pv
SEQUENCERCOMMON:=$(SEQUENCER)/common
SEQUENCERSEQ   :=$(SEQUENCER)/seq
SEQUENCERLEMON :=$(SEQUENCER)/lemon
SEQUENCERSNC   :=$(SEQUENCER)/snc

USR_INCLUDES += -I$(COMMON_DIR)
USR_INCLUDES += -I$(where_am_I)$(SEQUENCERPV)
USR_INCLUDES += -I$(where_am_I)$(SEQUENCERCOMMON)
USR_INCLUDES += -I$(where_am_I)$(SEQUENCERSEQ)
USR_INCLUDES += -I$(where_am_I)$(SEQUENCERSNC)

HEADERS += $(SEQUENCERSEQ)/seqCom.h
HEADERS += $(SEQUENCERSEQ)/seqStats.h
HEADERS += $(SEQUENCERSEQ)/seq_snc.h

SOURCES += $(SEQUENCERSEQ)/seq_main.c
SOURCES += $(SEQUENCERSEQ)/seq_task.c
SOURCES += $(SEQUENCERSEQ)/seq_ca.c
SOURCES += $(SEQUENCERSEQ)/seq_if.c
SOURCES += $(SEQUENCERSEQ)/seq_mac.c
SOURCES += $(SEQUENCERSEQ)/seq_prog.c
SOURCES += $(SEQUENCERSEQ)/seq_qry.c
SOURCES += $(SEQUENCERSEQ)/seq_cmd.c
SOURCES += $(SEQUENCERSEQ)/seq_queue.c

HEADERS += $(SEQUENCERCOMMON)/seq_mask.h
HEADERS += $(SEQUENCERCOMMON)/seq_prim_types.h
HEADERS += $(COMMON_DIR)/seq_release.h

HEADERS += $(SEQUENCERPV)/pv.h
HEADERS += $(SEQUENCERPV)/pvAlarm.h
HEADERS += $(SEQUENCERPV)/pvType.h

SOURCES += $(SEQUENCERPV)/pv.c

HEADERS += $(SEQUENCERSNC)/seqMain.c

CONFIGS += configure/RULES_SNCSEQ
CONFIGS += configure/CONFIG_SNCSEQ

TEMP_PATH :=$(where_am_I)O.$(EPICSVERSION)_$(T_A)
SNC       :=$(TEMP_PATH)/bin/snc

# lemon runs during the build: it comes from sequencer-native, through PATH.
LEMON     :=lemon

BINS += $(SNC)

vpath %.c   $(where_am_I)$(SEQUENCERSNC)
vpath %.h   $(where_am_I)$(SEQUENCERSNC)

# Relative to the build directory: re2c and lemon write the path of their input
# in #line directives, and absolute paths would end up in the -src package.
vpath %.re  ../$(SEQUENCERSNC)

$(notdir $(SOURCES:.c=$(DEP))): $(COMMON_DIR)/seq_release.h

$(COMMON_DIR)/seq_release.h:
	$(RM) $@
	$(PERL) $(where_am_I)$(SEQUENCERCOMMON)/seq_release.pl $(SEQ_VER) > $@

# Build snc together with the module, instead of only when installing BINS.
# Only in the build directory (third pass of driver.makefile), as that is where
# the objects and generated sources belong.
ifneq ($(filter O.%,$(notdir $(CURDIR))),)
build: $(SNC)
endif

SNC_OBJS := lexer.o snl.o main.o node.o var_types.o analysis.o gen_code.o \
            gen_ss_code.o gen_tables.o sym_table.o builtin.o type_check.o

# snl.h is generated, so it must exist before any of these is compiled.
$(SNC_OBJS): snl.h

# LDFLAGS includes OP_SYS_LDFLAGS, ARCH_DEP_LDFLAGS and the bitbake linker flags.
$(SNC): $(SNC_OBJS)
	@echo ""
	@echo ""
	@echo ">>>>> snc Init "
	$(RM) $@
	$(MKDIR) $(@D)
	$(CCC) -o $@ -L $(EPICS_BASE_LIB) -Wl,-rpath,$(EPICS_BASE_LIB) $(LDFLAGS) $(filter %.o, $^) -lCom
	@echo "<<<<< snc Done"
	@echo ""
	@echo ""

lexer.c: snl.re snl.h
	re2c -s -b -o $@ $<

# Grouped target: one lemon run generates both files.
snl.c snl.h &: $(addprefix ../$(SEQUENCERSNC)/, snl.lem snl.lt)
	$(RM) snl.c snl.h
	$(LEMON) o=. $<
