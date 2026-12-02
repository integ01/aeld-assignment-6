# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE
LICENSE = "LDD3"
NO_GENERIC_LICENSE[LDD3] = "LICENSE"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f098732a73b5f6f3430472f5b094ffdb"



SRC_URI = "git://git@github.com/integ01/aeld-assignment-7.git;protocol=ssh;branch=kernel-6.18-updates"

# Modify these as desired
PV = "1.0+git"
SRCREV = "49ab8239ad12cf8e7c389503b82bd8adcb90cd19"

inherit module

#EXTRA_OEMAKE:append:task-install = " -C ${STAGING_KERNEL_DIR} M=${S}"
#Cluade fix:
#RPROVIDES:${PN} += "kernel-module-scull kernel-module-faulty kernel-module-hello"
#KERNEL_MODULE_AUTOLOAD += "scull faulty"
EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"


# Unable to find means of passing kernel path into install makefile - if kernel path is hardcoded you will need to patch the makefile. Note that the variable KERNEL_SRC will be passed in as the kernel source path.
SRC_URI += "file://misc-modules-start-stop"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "misc-modules-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 97"

FILES:${PN} += "${sysconfdir}/init.d/misc-modules-start-stop"

do_install:append () {
        install -d ${D}${sysconfdir}/init.d
        install -m 0755 ${UNPACKDIR}/misc-modules-start-stop ${D}${sysconfdir}/init.d/
}
