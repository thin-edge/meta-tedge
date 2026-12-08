SRCREV_tedge = "f71e3c141e683f0fdebb348cc4baafa20745a687"
SRCREV_tedge-services = "82b04d374890f48d885953570ff101c551660a0b"
SRCREV_FORMAT = "tedge"
S = "${WORKDIR}/git"

TEDGE_EXCLUDE = "c8y-firmware-plugin"

require tedge.inc
require tedge-diag.inc
require tedge-log.inc
require tedge-config.inc
require tedge-flows.inc
