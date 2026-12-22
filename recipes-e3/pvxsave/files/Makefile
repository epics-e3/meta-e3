# Copyright (C) 2025  European Spallation Source ERIC

# This program is free software: you can redistribute it and/or modify
# it under the terms of the GNU General Public License as published by
# the Free Software Foundation, either version 3 of the License, or
# (at your option) any later version.

# This program is distributed in the hope that it will be useful,
# but WITHOUT ANY WARRANTY; without even the implied warranty of
# MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
# GNU General Public License for more details.

# You should have received a copy of the GNU General Public License
# along with this program.  If not, see <https://www.gnu.org/licenses/>.


# The following lines are required
include $(E3_REQUIRE_TOOLS)/driver.makefile

# Module paths
APP := pvxsaveApp
APPSRC := $(APP)/src

HEADERS += $(APPSRC)/pvxsave/pvxsave.h
KEEP_HEADER_SUBDIRS += $(APPSRC)

SOURCES += $(APPSRC)/inithooks.cpp
SOURCES += $(APPSRC)/pvxsave.cpp
SOURCES += $(APPSRC)/serialize.cpp
SOURCES += $(APPSRC)/timer.cpp

DBDS += $(APPSRC)/pvxsave.dbd

SCRIPTS += $(wildcard ./iocsh/*.iocsh)
