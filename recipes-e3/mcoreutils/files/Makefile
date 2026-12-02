#
#  Copyright (c) 2018 - Present  European Spallation Source ERIC
#
include $(E3_REQUIRE_TOOLS)/driver.makefile

APP := MCoreUtilsApp
APPSRC := $(APP)

USR_INCLUDES += -I$(where_am_I)$(APPSRC)

USR_CFLAGS += -DVERSION=\"$(LIBVERSION)\"

SOURCES += $(APPSRC)/threadShow.c
SOURCES += $(APPSRC)/threadRules.c
SOURCES += $(APPSRC)/memLock.c
SOURCES += $(APPSRC)/shellCommands.c
SOURCES += $(APPSRC)/utils.c

DBDS += $(APPSRC)/mcoreutils.dbd
