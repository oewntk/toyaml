package org.oewntk.yaml.out

val IGNORED_SYMMETRIC_SYNSET_RELATIONS = setOf(
    "hyponym",
    "instance_hyponym",

    "holonym",
    "holo_location",
    "holo_member",
    "holo_part",
    "holo_portion",
    "holo_substance",

    "is_entailed_by",
    "is_caused_by",
    "is_exemplified_by",
    "has_domain_region",
    "has_domain_topic",
)

val IGNORED_SYMMETRIC_SYNSET_RELATIONS_IN_NAMES = setOf(
    "holo_member",
    "holo_part",
)

val IGNORED_SYMMETRIC_SENSE_RELATIONS = setOf(
    "has_domain_region",
    "has_domain_topic",
    "is_exemplified_by",
)