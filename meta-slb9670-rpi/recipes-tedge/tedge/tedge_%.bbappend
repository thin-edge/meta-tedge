inherit useradd
RDEPENDS:${PN} += "tpm2-tss"
DEPENDS += "tpm2-tss"
# Create the tss group here as well (same gid as in tpm2-tss), as tpm2-tss is not guaranteed to be
# installed when tedge is restored from the sstate cache, which makes groupmems fail
GROUPADD_PARAM:${PN}:append = "; --system --gid 114 tss"
GROUPMEMS_PARAM:${PN} += " -a tedge -g tss;"
