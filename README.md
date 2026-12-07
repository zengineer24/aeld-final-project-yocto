# aeld-final-project-yocto
This repository contains all files for the yocto portion of the the aeld final project.
You can view the Project Overview page here: https://github.com/zengineer24/aeld-final-project/wiki/Project-Overview

**Please note:**
For security purposes configuration files were not included in the repo. In order to recreate the exact setup add the following content to a wpa_supplicant.conf file located in /meta-sysconf/recipes-config/wifi-config/files/

```ctrl_interface=/var/run/wpa_supplicant
ctrl_interface_group=0
update_config=1
network={
	ssid="<your_ssid>"
	psk=<hashed password using wpa_passphrase command>
  	proto=RSN
  	key_mgmt=WPA-PSK
  	pairwise=CCMP
  	auth_alg=OPEN
}
```

Additionally, create another file in the same files directory called mqtt.conf. In the file add the mqtt broker's username on the first line and password on the second line which will be used by the application to connect to the broker.
