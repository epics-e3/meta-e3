include ${E3_REQUIRE_TOOLS}/driver.makefile

# To enable autosaveBuild, use dbLoadRecordsHookRegister.  (But it doesn't
# appear in EPICS base until 3.14.12.5, so disable by default for now.)
# ESS uses the more than 3.14.12.5, so we enable them by default

USR_CFLAGS   += -DDBLOADRECORDSHOOKREGISTER
USR_CFLAGS   += -DUSE_TYPED_RSET

USR_CFLAGS   += -Wno-unused-variable
USR_CFLAGS   += -Wno-unused-function
USR_CPPFLAGS += -Wno-unused-variable
USR_CPPFLAGS += -Wno-unused-function


ASAPP:=asApp
ASAAPDB:= $(ASAPP)/Db
ASAPPSRC:= $(ASAPP)/src

#include files
HEADERS += $(ASAPPSRC)/os/Linux/osdNfs.h


#os independent code
SOURCES += $(ASAPPSRC)/dbrestore.c
SOURCES += $(ASAPPSRC)/save_restore.c
SOURCES += $(ASAPPSRC)/initHooks.c
SOURCES += $(ASAPPSRC)/fGetDateStr.c
SOURCES += $(ASAPPSRC)/configMenuSub.c
SOURCES += $(ASAPPSRC)/nfs_utils.c

#os dependent code
SOURCES += $(ASAPPSRC)/os/Linux/osdNfs.c

#DO NOT relocate verify.c file
#os independent code
SOURCES += $(ASAPPSRC)/verify.c

DBDS    += $(ASAPPSRC)/asSupport.dbd

SCRIPTS += $(wildcard ./iocsh/*.iocsh)

TEMPLATES += template/save_restoreStatus.db
TEMPLATES += $(ASAAPDB)/configMenu.db

TEMPLATES += $(ASAAPDB)/configMenuNames.req
TEMPLATES += $(ASAAPDB)/configMenu.req
TEMPLATES += $(ASAAPDB)/configMenu_settings.req

SUBS += template/save_restorePassX.substitutions

USR_DBFLAGS += -I$(where_am_I)/template

USR_INCLUDES += -I$(COMMON_DIR)

asVerify.o: $(COMMON_DIR)/autosave_release.h
$(COMMON_DIR)/autosave_release.h:
	$(PERL) $(where_am_I)$(ASAPPSRC)/autosave_release.pl $(AUTOSAVE_RELEASE) > $@

########################################################
#
# Special code for asVerify
#
########################################################

ASVERIFY_SOURCES += verify.c
ASVERIFY_SOURCES += asVerify.c

# asVerify will be installed in $(E3_SITEMODS_PATH)/autosave/$(E3_MODULE_VERSION)/bin/asVerify
TEMP_PATH :=$(where_am_I)O.$(EPICSVERSION)_$(T_A)
ASVERIFY  :=$(TEMP_PATH)/bin/asVerify

BINS += $(ASVERIFY)

$(foreach s,$(ASVERIFY_SOURCES),$(eval vpath $s $(where_am_I)$(ASAPPSRC)))

# This is similar to what is done for e3-sequencer. See the comment here:
#
# https://gitlab.esss.lu.se/e3/wrappers/core/e3-sequencer/-/blob/49499146/sequencer.Makefile#L95-L109
#
# for more information.
$(DEPFILE): $(ASVERIFY)

$(ASVERIFY): $(ASVERIFY_SOURCES:.c=.o)
	@echo ""
	@echo ">>>>> asVerify Init "
	$(RM) $(ASVERIFY)
	$(MKDIR) -p $(TEMP_PATH)/bin
	$(CCC) -o $@ $(LDFLAGS) -L$(EPICS_BASE_LIB) $(OP_SYS_LDFLAGS) $(ARCH_DEP_LDFLAGS) $^ -lca -lCom
	@echo "<<<<< asVerify Done"
	@echo ""
