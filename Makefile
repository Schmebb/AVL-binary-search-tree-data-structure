JAVAC = javac
JAVA = java
JAVADOC = javadoc
SRC = src
BIN = bin
DOC = doc

SOURCES := $(shell find $(SRC) -name "*.java")
CLASSES := $(SOURCES:$(SRC)/%.java = $(BIN)/%.class)

DOC_SOURCES = $(SRC)/Start.java $(SRC)/AutomatedExperiment.java $(SRC)/AVLTree.java

.PHONY: all Start BST doc clean

all: Start

$(BIN)/%.class: $(SRC)/%.java
	@mkdir -p $(BIN)
	$(JAVAC) -d $(BIN) $<

Start: $(CLASSES)
#	javac Start.java
#	java Start
	$(JAVA) -cp $(BIN) Start
	@mkdir -p $(DOC)
	echo "Binary Tree and Binary Search Tree don't have documentation because documenting them again is redundant. It was done in assignment 1." > javadoc_errors.log
	$(JAVADOC) -d $(DOC) $(DOC_SOURCES) 2>> javadoc_errors.log

	python3 main.py
