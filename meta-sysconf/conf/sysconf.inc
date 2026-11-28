LICENSE_FLAGS_ACCEPTED = "synaptics-killswitch"
EXTRA_IMAGE_FEATURES += " post-install-logging ssh-server-dropbear"
CORE_IMAGE_EXTRA_INSTALL += " packet-processor wpa-supplicant wireless-regdb-static" 

INHERIT += "extrausers"
PASSWD = "\$5\$2WoxjAdaC2\$l4aj6Is.EWkD72Vt.byhM5qRtF9HcCM/5YpbxpmvNB5"
EXTRA_USERS_PARAMS = "usermod -p '${PASSWD}' root;"

WIRELESS_REGDOM = "US"
