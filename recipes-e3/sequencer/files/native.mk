# Builds lemon and snc for the build machine, without the EPICS build system.
# CC, CFLAGS, CPPFLAGS and LDFLAGS come from the bitbake environment.
# Required variables: SRC, SEQ_VER and EPICS_INCLUDE.

SNC_OBJS := lexer.o snl.o main.o node.o var_types.o analysis.o gen_code.o \
            gen_ss_code.o gen_tables.o sym_table.o builtin.o type_check.o

INCLUDES := -I. -I$(SRC)/snc -I$(SRC)/common -I$(EPICS_INCLUDE) \
            -I$(EPICS_INCLUDE)/os/Linux -I$(EPICS_INCLUDE)/compiler/gcc

# As in EPICS base: the code is not ready for the C23 default of GCC 15.
STD := -std=gnu17

vpath %.c $(SRC)/snc $(SRC)/lemon

all: lemon snc

lemon: lemon.o
	$(CC) $(CFLAGS) -o $@ $^ $(LDFLAGS)

snc: $(SNC_OBJS)
	$(CC) $(CFLAGS) -o $@ $^ $(LDFLAGS) -lCom

%.o: %.c
	$(CC) $(STD) $(INCLUDES) $(CPPFLAGS) $(CFLAGS) -c -o $@ $<

# Generated headers must exist before any of these is compiled.
$(SNC_OBJS): snl.h seq_release.h

seq_release.h: $(SRC)/common/seq_release.pl
	perl $< $(SEQ_VER) > $@

lexer.c: $(SRC)/snc/snl.re
	re2c -s -b -o $@ $<

# Grouped target: one lemon run generates both files.
snl.c snl.h &: $(SRC)/snc/snl.lem $(SRC)/snc/snl.lt lemon
	./lemon o=. $<

.PHONY: all
.DELETE_ON_ERROR:
