# Copyright (C) 2025  European Spallation Source ERIC

include $(E3_REQUIRE_TOOLS)/driver.makefile

APP := displayformApp
APPSRC := $(APP)/src
APPDB := $(APP)/Db

TEMPLATES += $(wildcard $(APPDB)/*.template)

SOURCES += $(APPSRC)/lttb.cpp
SOURCES += $(APPSRC)/demo.cpp

DBDS += $(APPSRC)/displayform.dbd

SCRIPTS += $(wildcard iocsh/*.iocsh)
