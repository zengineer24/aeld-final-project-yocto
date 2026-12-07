# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# TODO: Set this  with the path to your assignments rep.  Use ssh protocol and see lecture notes
# about how to setup ssh-agent for passwordless access
SRC_URI = "git://github.com/zengineer24/aeld-final-project.git;protocol=https;branch=main"
#SRC_URI[sha256sum] = "125dd121ccacc20168dfe6b40c41ee7c03b5cf186b3a8afda8b2c5e830a5e123"

PV = "1.0+git${SRCPV}"
# TODO: set to reference a specific commit hash in your assignment repo
SRCREV = "97a1653f2d0ea58d63ebb836cd9239ffa3260a3d"

DEPENDS += "libnl"
RDEPENDS:${PN} += "libnl"

DEPENDS += "paho-mqtt-c"
RDEPENDS:${PN} += "paho-mqtt-c"
# This sets your staging directory based on WORKDIR, where WORKDIR is defined at 
# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-WORKDIR
# We reference the "server" directory here to build from the "server" directory
# in your assignments repo
S = "${WORKDIR}/git/packet_processor/src"

#inherit update-rc.d
# TODO: Add the aesdsocket application and any other files you need to install
# See https://git.yoctoproject.org/poky/plain/meta/conf/bitbake.conf?h=kirkstone
FILES:${PN} += "${bindir}/packet_processor"
# TODO: customize these as necessary for any libraries you need for your application
# (and remove comment)

TARGET_CFLAGS += "-I${RECIPE_SYSROOT}/usr/include/libnl3 -I${RECIPE_SYSROOT}/usr/include/paho-mqtt-c"
TARGET_LDFLAGS += "-lnl-3 -lnl-genl-3 -lnl-route-3 -lm -lpthread -lpaho-mqtt3cs" 
#INITSCRIPT_PACKAGES="${PN}"
#INITSCRIPT_NAME:${PN}="S99aesdsocket"

do_configure () {
	:
}

do_compile () {
	oe_runmake
}

do_install () {
	# TODO: Install your binaries/scripts here.
	# Be sure to install the target directory with install -d first
	# Yocto variables ${D} and ${S} are useful here, which you can read about at 
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-D
	# and
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-S
	# See example at https://github.com/cu-ecen-aeld/ecen5013-yocto/blob/ecen5013-hello-world/meta-ecen5013/recipes-ecen5013/ecen5013-hello-world/ecen5013-hello-world_git.bb
	install -d ${D}${bindir}
	install -m 0755 ${S}/packet_processor ${D}${bindir}/
	#install -d ${D}${sysconfdir}/init.d
	#install -m 0755 ${S}/S99aesdsocket ${D}${sysconfdir}/init.d/S99aesdsocket
}

