inherit useradd

# Used fix uid/gid to avoid permission problems on /data
GROUPADD_PARAM:${PN} = "--system --gid 960 mosquitto"
USERADD_PARAM:${PN} = "--system --no-create-home --shell /bin/false --uid 961 --gid 960 mosquitto"

do_install:append () {
    # Add include to mosquitto.conf so tedge specific conf will be loaded
    echo "include_dir /etc/tedge/mosquitto-conf" >> "${D}${sysconfdir}/mosquitto/mosquitto.conf"
    echo "log_dest syslog" >> "${D}${sysconfdir}/mosquitto/mosquitto.conf"

    # Delay restarts, otherwise systemd gives up starting the service if the listener's ip address
    # is not available yet during boot. Edit the installed file rather than using a patch, as the
    # upstream service definition differs between mosquitto versions
    sed -i -e '/^RestartSec=/d' -e '/^Restart=/a RestartSec=5' ${D}${systemd_system_unitdir}/mosquitto.service
    if ! grep -q '^RestartSec=5$' ${D}${systemd_system_unitdir}/mosquitto.service; then
        bbfatal "Failed to set RestartSec in mosquitto.service"
    fi

    # Remove logging as it will break read-only file setups
    sed -i -e '\|/var/log/mosquitto|d' ${D}${systemd_system_unitdir}/mosquitto.service
}
