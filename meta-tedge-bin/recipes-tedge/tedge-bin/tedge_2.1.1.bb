# Architecture variables
ARCH_REPO_CHANNEL = "release"
ARCH_VERSION = "2.1.1"
SRC_URI[aarch64.md5sum] = "9e5faaf87ea5d400fa922d7391810db9"
SRC_URI[armv6.md5sum] = "8ccddf4b68831722530d3e422fc2f463"
SRC_URI[armv7.md5sum] = "e9c0d0c7478afb7210afe67c0f898665"
SRC_URI[x86_64.md5sum] = "ce14ee3e0993fde4b4654ab8cb129171"
SRC_URI[riscv64.md5sum] = "0a1336c078119eca860325ef649b4a9a"

# Init manager variables
INIT_REPO_CHANNEL = "community"
INIT_VERSION = "0.7.7"
SRC_URI[openrc.md5sum] = "6ba95e9dcd20606f145828edf989db76"
SRC_URI[systemd.md5sum] = "a76a06d926b5ba85fa707fe76b6fef7a"
SRC_URI[sysvinit.md5sum] = "cb569a58d967dcf8f09b4260d2d55a0a"

# checkout source
SRCREV_tedge = "f71e3c141e683f0fdebb348cc4baafa20745a687"
SRCREV_FORMAT = "tedge"
SRC_URI += "git://git@github.com/thin-edge/thin-edge.io.git;protocol=https;branch=main;name=tedge"

require tedge.inc
require tedge-diag.inc
require tedge-log.inc
require tedge-config.inc
require tedge-flows.inc
