# Changelog

## [0.11.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.10.4...v0.11.0) (2026-12-01)


### Features

* add mapper for "Studieneinschluss" ([#252](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/252)) ([920659b](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/920659b31637d823c878f4f6f49d86bf792b868c))
* handle other possible date formats ([#260](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/260)) ([fa1e477](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/fa1e477749133a78f2c5c2a246c9dedcf40f4bdb))


### Bug Fixes

* handle possible missing propcat version ([#259](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/259)) ([5d86f8d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5d86f8d7631d79bfe52af8b98ec3ace10d588cda))
* ignore deleted procedures when finding latest procedure ([#254](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/254)) ([2ba1f67](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/2ba1f675b4a50eb0f778527a65bbe504c9cc085d))
* ignore mv consent without date ([#256](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/256)) ([0713b4f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/0713b4f756a5b89ce5c5bb9ebba9f4f9f662fea4))
* rebiopsy request handling ([#257](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/257)) ([c472e46](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c472e4645c8d93374c5c9e44579f0a424515d022))
* response (follow-up) handling ([#258](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/258)) ([d1eab7c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/d1eab7cad9e0a8cc9ba6c1dc8d8a0b6ad82c0032))


### Miscellaneous Chores

* release 0.11.0 ([ef2db96](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ef2db9693b5cecdcc7ab61ce46d37b988505be2d))

## [0.10.4](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.10.3...v0.10.4) (2026-11-26)


### Bug Fixes

* add board type ([#251](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/251)) ([03575ec](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/03575ecc36fb29d5fc0edc1799bb2caf54f872c5))
* handling of incomplete ATC code groups ([#249](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/249)) ([62c7242](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/62c724206c1c44ed6dc86a05d86101486cd3a1b4))
* normalize ICD-10-GM and ICD-O-3 catalog versions ([#245](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/245)) ([d74f3dd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/d74f3dd295cd7c004019fa590dc089142aa93e20))

## [0.10.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.10.2...v0.10.3) (2026-11-23)


### Bug Fixes

* use date of death from patient object if nothing else available ([fd7a15a](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/fd7a15a08c3d0add1f874d7ffdc7cef3abb82acf))

## [0.10.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.10.1...v0.10.2) (2026-11-23)


### Features

* use patient or KPA patient date of death ([#241](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/241)) ([c708c82](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c708c820b03af66d56d2b76813e310cf0e0fdef9))

## [0.10.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.10.0...v0.10.1) (2026-10-05)


### Bug Fixes

* error in medication deserialization ([#238](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/238)) ([65717e3](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/65717e3f40e62739d6886e286620b3dc41b6c132))

## [0.10.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.9.3...v0.10.0) (2026-09-02)


### ⚠ BREAKING CHANGES

* use dependency 'mtb-model' ([#182](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/182))

### Miscellaneous Chores

* use dependency 'mtb-model' ([#182](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/182)) ([476a943](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/476a9438260fb92909a7a7299670d7c631744f05))

## [0.9.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.9.2...v0.9.3) (2026-08-19)


### Features

* add CNV mapping ([#204](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/204)) ([84c2e60](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/84c2e601771052a02b52a6a0f53271b888c59dbe))
* **dnpm-to-fhir:** add onco TNM ([#219](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/219)) ([05437ad](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/05437adfcd8071643f737b12fb92453e71a35549))
* **dnpm-to-fhir:** check for possible null values ([f0e2c62](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f0e2c6203d1352e8f40e80cc1ee758db60dd655b))
* example for simpla variants mapping ([#203](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/203)) ([382f4ec](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/382f4ec5095fe7dd08070c92f76620c6d8665fa5))
* example mapping for DNPM to FHIR ([#201](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/201)) ([00fd106](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/00fd10659aaad4dfeb377826ed112942b87b5d07))


### Bug Fixes

* add RNA fusion transcript ID system ([#234](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/234)) ([5301d16](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5301d16087fdc9a9b31e17d3f17b5a9e0039b992))
* use other system for HGVS coding ([8b67e51](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8b67e51a8cd0b6cf3a4d5405954039e47cffc3ba))

## [0.9.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.9.1...v0.9.2) (2026-06-23)


### Bug Fixes

* use tumor-morphology from DNPM UF Histologie ([#199](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/199)) ([76312ce](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/76312cee2a0c0c7af2b273a2f817a9c97cab0775))

## [0.9.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.9.0...v0.9.1) (2026-06-22)


### Features

* map specimens from care-plan without recommendations ([#196](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/196)) ([48c9c7e](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/48c9c7e5a9ac70e804ed0f32964222084211623a))

## [0.9.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.9...v0.9.0) (2026-06-22)


### Features

* add PathologiebefundCatalogue ([#193](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/193)) ([df9dcba](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/df9dcbac517446c4c5803d0e988e9484eb13ed9b))
* add PathologiebefundToSpecimenDataMapper ([#194](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/194)) ([e5e6389](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e5e6389dcb41165805d19c980ad997e38231bc73))
* ignore blank reasonMissingResearchConsent ([#190](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/190)) ([47fa639](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/47fa639ad938b1bc5dc4f6c522a0afbf4c1054f0))
* ignore items with blank ecog in FollowUps ([#192](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/192)) ([ee1393f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ee1393f2a76c95bac8b594af33cf11e20bf6dfc4))
* map TumorHistology from Pathologiebefund ([#195](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/195)) ([6d49813](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6d49813b8d943f0879ab9f076d2f087edb7dd410))


### Miscellaneous Chores

* release 0.9.0 ([5c0f2de](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5c0f2de64f1351b6d46774f64e1089c201aa4adf))

## [0.8.9](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.8...v0.8.9) (2026-06-10)


### Features

* do not sort follow up history ([#189](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/189)) ([afc7858](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/afc7858eddcb082d54b0ca658b802c9d2a265a0d))
* export study from form fields ([#188](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/188)) ([9d929ec](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/9d929ecbff259ff75ba106ede86d7c6f252a12c5))
* ignore empty study JSON in EinzelempfehlungStudieDataMapper ([#186](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/186)) ([4b21e7f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4b21e7f6f78b3983fc6dbefaf437527588169894))

## [0.8.8](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.7...v0.8.8) (2026-06-05)


### Features

* add method to simply consume a successful try ([#185](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/185)) ([2b4ff66](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/2b4ff669f3d5660833b2cfedec28a4a7803b2959))
* export ECOG status from FollowUp form ([#183](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/183)) ([cd53638](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/cd53638885104e5efc32c8f2b6d01ee996c1f52b))

## [0.8.7](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.6...v0.8.7) (2026-05-27)


### Features

* use systemic therapies without filtering ([967d534](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/967d5341c8557cbd51fcb320fd810548ecf7fe52))

## [0.8.6](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.5...v0.8.6) (2026-05-27)


### Features

* allow follow-up therapies without start date ([#178](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/178)) ([a138443](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a13844379cba2326a3c8c8faae15ea831e77ce32))
* allow onco procedures without start date ([#180](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/180)) ([c6416d4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c6416d46a4ef0bbf395d66a9b887747b9879356d))

## [0.8.5](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.4...v0.8.5) (2026-05-27)


### Bug Fixes

* mapping of diagnosis within follow-up therapielinie ([#176](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/176)) ([ad5e60c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ad5e60cf21539e7aa320b0dfcefdeb80145db7f6))

## [0.8.4](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.3...v0.8.4) (2026-05-26)


### Features

* ignore systemic therapies without history completely ([fa85c2d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/fa85c2d3c58f93aef2f86ce20006f7117b4b0775))

## [0.8.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.2...v0.8.3) (2026-05-26)


### Features

* hide all empty follow-up related lists in export ([ac33874](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ac338743bc083cea2bcedf6ca480f6aac1de6792))


### Bug Fixes

* do not use empty history in systemic therapy ([79cad0d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/79cad0da3335f4823c17ebf0427a0782cc23b3cd))

## [0.8.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.1...v0.8.2) (2026-05-26)


### Bug Fixes

* do not use empty systemicTherapies - use null instead ([184d268](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/184d26844cd3ba488073c8bba36877d2cbcdad2d))

## [0.8.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.8.0...v0.8.1) (2026-05-22)


### Bug Fixes

* set Java compiler source encoding to UTF-8 ([#170](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/170)) ([5dbc118](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5dbc118c823347e49db797e45ce987d02e267a9e))

## [0.8.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.7.2...v0.8.0) (2026-05-18)


### ⚠ BREAKING CHANGES

* export findings without recommendations ([#159](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/159))

### Features

* export claim responses from follow-up form ([#165](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/165)) ([9b11cda](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/9b11cda0fab60d61dae8ac955a99f1bf681bea8e))
* export claims from follow-up form ([#164](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/164)) ([3b0b106](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3b0b106a66364e22f81b28d38525e4146534ec43))
* export findings without recommendations ([#159](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/159)) ([f7408a3](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f7408a38bc047e21447435a87d51f872e9805d70))
* export responses from follow-up form ([#167](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/167)) ([680b064](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/680b064302f121bfeb03b2055730241ccfacc5e2))
* filter follow-up-items to be exported ([#168](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/168)) ([4c2452c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4c2452c7e07eb6cb0d821c240c912e6553c641cd))
* initial support for systemic therapies ([#163](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/163)) ([c1ff5fd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c1ff5fdc955e7a268782b1ba95ee270f799dfc11))
* only add municipality code if available ([#166](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/166)) ([40bcde1](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/40bcde14b03d9b0d488fdc353e4d72204c407af3))

## [0.7.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.7.1...v0.7.2) (2026-05-11)


### Bug Fixes

* return input on first three-letter code match ([b8dd479](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b8dd479fabaeacdb4504622952ad4f12b3c09dfb))

## [0.7.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.7.0...v0.7.1) (2026-05-11)


### Features

* simplified protein change mapper ([#160](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/160)) ([6e183f1](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6e183f124b3117dd6b7fb3697a3447978273f500))


### Bug Fixes

* update dto library to v0.3.0 ([#157](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/157)) ([83119f6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/83119f61f2d995a71c3feb148694d46e6a2f7225))

## [0.7.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.6.0...v0.7.0) (2026-05-08)


### ⚠ BREAKING CHANGES

* map plain text pipeline names to URIs ([#156](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/156))

### Features

* export DNA fusions ([#151](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/151)) ([8a2a657](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8a2a657fd29303104332133cc39246543aed7db2))
* export RNA fusions ([#155](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/155)) ([7ab3ed3](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/7ab3ed33e1d6cc397ffbb0305eb72cb6e3ab02b9))
* map plain text pipeline names to URIs ([#156](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/156)) ([18269b5](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/18269b59dc11740d531985412495b4097b1470a8))

## [0.6.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.5...v0.6.0) (2026-04-20)


### ⚠ BREAKING CHANGES

* add follow ups related to KPA form ([#144](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/144))
* add data catalogue for follow ups ([#143](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/143))

### Features

* add data catalogue for follow ups ([#143](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/143)) ([b4fd571](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b4fd57118ed7d013688a05bb9fe38cd38daf5832))
* add follow ups related to KPA form ([#144](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/144)) ([8a67c94](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8a67c9440f3f8e0255b993b002813ae4aea37192))
* use ik and kvnr in CustomMetadataDataMapper ([1be2acf](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1be2acfbfcf14af283229d126838f1221bfda539))


### Bug Fixes

* field name in example CustomMetadataDataMapper ([#141](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/141)) ([acfe3a4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/acfe3a49e4994bd7cdf6372b323773c4f56c3532))
* use term "ik" instead of "kvnr" ([2b5c833](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/2b5c833be15d7b8969476e07578141167a3495ae))

## [0.5.5](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.4...v0.5.5) (2026-02-17)


### Bug Fixes

* add delins, ins, del, dup mapping ([#139](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/139)) ([e4d5782](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e4d5782abf39410b8da68fbb4be7e440b7715d93))
* add frameshift and silent protein change mapping ([#137](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/137)) ([32993e8](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/32993e8d1edef1328138607711a5cba6ff0a3f3c))

## [0.5.4](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.3...v0.5.4) (2026-02-10)


### Bug Fixes

* add default values for sequencer and kit ([#135](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/135)) ([f722dc4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f722dc4ca9c85418392cf2df11196f074cda27da))

## [0.5.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.2...v0.5.3) (2026-02-09)


### Features

* ignore empty research consent reason ([#131](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/131)) ([705aba6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/705aba682d8658f57f0da0d9e563a4e24d566303))


### Bug Fixes

* use correct case in table columns ([#133](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/133)) ([b4b4e76](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b4b4e7652fd7f516c40c051528f78c638f3001f2))

## [0.5.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.1...v0.5.2) (2026-02-09)


### Features

* add empty transfer TAN to metadata ([#129](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/129)) ([758bf61](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/758bf61cdfcfa41af38a36314daf976a69468132))

## [0.5.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.5.0...v0.5.1) (2026-02-04)


### Features

* NM-Nummer and corresponding RefSeq-System for transcriptId ([#125](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/125)) ([aae1243](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/aae12434404855da6c09c6d8f4adcb9e84c8e6cb))


### Bug Fixes

* topgraphy system to fit kdk Köln requirements ([#126](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/126)) ([a0987fe](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a0987fe3cf97764cdc2c6d02588154dd7086322e))

## [0.5.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.4.4...v0.5.0) (2026-02-03)


### ⚠ BREAKING CHANGES

* remove reference filter ([#124](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/124))

### Features

* extract reason for missing broad consent ([#119](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/119)) ([ef2b4bc](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ef2b4bc2f79f2c9ab23f5b6a6c3e4b500c53de9e))
* remove reference filter ([#124](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/124)) ([5103346](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5103346ee55be2a302e1a061fdeb46e79de950b3))


### Bug Fixes

* handle blank form fields "untersucht" and "evhgncid" ([#123](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/123)) ([4203f36](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4203f361ee55eefd7580f3507298ea79ec8beae5))

## [0.4.4](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.4.3...v0.4.4) (2026-01-28)


### Features

* Add ICD-o3 system, display and version to kpa diagnosis ([#116](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/116)) ([9390200](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/93902006c9c799495897899337d43d80c1db140c))

## [0.4.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.4.2...v0.4.3) (2026-01-27)


### Features

* do not filter incomplete data ([#115](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/115)) ([85709a1](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/85709a1b0d3ca6cbb96088666522be46c6bb78f3))
* do not filter missing position, altAllele and refAllele ([#111](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/111)) ([5806c22](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5806c22addc0e641e9da896b0aabe64186e0f969))
* get simple variant data from form as default ([#114](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/114)) ([422172d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/422172da6d28a68fd812bb694d5baa6e4843eb13))

## [0.4.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.4.1...v0.4.2) (2026-01-22)


### Features

* extract sequencing metadata from the corresponding property catalog as it can be documented in MolGen ([#110](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/110)) ([994478f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/994478f0e58d1e53260fce698b807dff3d261773))
* map short protein change to required long form ([#109](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/109)) ([454e907](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/454e907d70beebb6c270c277e2c6d3067e70eb8f))
* map simple variants without (optional) end position ([#107](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/107)) ([180da19](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/180da199ac74643d651040c1e03ac8b7471f4ac2))

## [0.4.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.4.0...v0.4.1) (2026-01-09)


### Features

* RecommendationsMissing and NoSequencingPerformedReason ([3b76eca](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3b76ecaf3cc347ed11ad736744ddc015a96040a6))
* RecommendationsMissing and NoSequencingPerformedReason ([#104](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/104)) ([3b76eca](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3b76ecaf3cc347ed11ad736744ddc015a96040a6))

## [0.4.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.3.2...v0.4.0) (2026-01-02)


### ⚠ BREAKING CHANGES

* accept missing ecog and fail in DNPM:DIP ([#103](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/103))

### Features

* revert commit d35e850 due to DNPM:DIP changes ([#95](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/95)) ([29846ae](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/29846aedbd276b1f5d836c76ea52d4f6a39cff81))


### Bug Fixes

* accept missing ecog and fail in DNPM:DIP ([#103](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/103)) ([7132157](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/7132157ae0040645af862b42ba062c11f1421e64))
* return null if ecog date is missing ([#101](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/101)) ([8484a0f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8484a0f164eeeb01944cac710f818b474aba00bf))

## [0.3.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.3.1...v0.3.2) (2025-12-29)


### Features

* extract propcat entries from data catalogues ([#88](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/88)) ([77721d6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/77721d6b811a2e1192034ae8f9e629c6bae72834))
* ignore invalid evidence grading ([#92](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/92)) ([3a4b232](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3a4b2329be2d2546b69c55ba3abd1cb7714c320e))

## [0.3.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.3.0...v0.3.1) (2025-12-19)


### Features

* use "fresh-tissue" as sample-conservation in case "blood" ([#85](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/85)) ([1223d2e](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1223d2eccce5a24a3a0a308e1c633afea8214e7f))


### Bug Fixes

* map "EudraCT" from PropCat as value for study system ([#86](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/86)) ([18e8d37](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/18e8d37e420436032767cbd03c7e5a5aad9405ae))

## [0.3.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.5...v0.3.0) (2025-12-15)


### ⚠ BREAKING CHANGES

* update dto lib to version 0.2.0 ([#83](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/83))

### deps

* update dto lib to version 0.2.0 ([#83](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/83)) ([9a63d67](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/9a63d6798a01f9afe2e350e0031040d207f02389))

## [0.2.5](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.4...v0.2.5) (2025-12-15)


### Features

* add try-catch chain and related methods ([#77](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/77)) ([a28989c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a28989cd73a31ea5d76526c7f9ab957a7945b7e7))
* add tuple result values for try-catch chain ([#79](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/79)) ([8e4681d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8e4681d54a7bc18a2454dd8a568bcf4174121b44))
* ignore diagnosis mapping errors from [#63](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/63) ([#80](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/80)) ([e0126bf](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e0126bf5344ac327adef7eab6c9622c271806b66))
* try/catch for procedures and therapies ([#82](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/82)) ([00e0b47](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/00e0b479ae4514215b8c800590d7d5b243fd227c))

## [0.2.4](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.3...v0.2.4) (2025-12-10)


### Features

* add IgnorableMappingException and related method ([#75](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/75)) ([284c984](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/284c9848250f820d39f535b4b387a692852749f3))
* add study name as display to study references ([#69](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/69)) ([239a3ef](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/239a3ef829d2084e78c46a482031c76f38aaa8fa))

## [0.2.3](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.2...v0.2.3) (2025-12-09)


### Bug Fixes

* missing evidenzlevel ([#67](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/67)) ([6ae4e17](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6ae4e170237c0db43243618fecbc5f2509f38b76))

## [0.2.2](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.1...v0.2.2) (2025-12-09)


### Features

* add further null checks and marks ([#62](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/62)) ([3fcab12](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3fcab12e4e612e082933f24e4996229b1262a323))


### Bug Fixes

* bunch of potiential NPEs ([#66](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/66)) ([7b5d979](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/7b5d9798dfc9294b56d3c9072c5be0658dd6e714))
* multiple records for deleted KPA ([#65](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/65)) ([3a7e67f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3a7e67fd52729dabf8b6529ec431d16400de7bdc))
* TNM-T should not include null codes ([#59](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/59)) ([4b2d143](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4b2d1438745c8795d407d3fe54229bce7284db21))

## [0.2.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.2.0...v0.2.1) (2025-12-05)


### Features

* add nullchecks in diagnosis mapper ([#56](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/56)) ([e388db4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e388db4c727e688edd86f30de7421f53c39f2859))
* sanitize values for TNM-T ([#58](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/58)) ([d35e850](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/d35e850fd922333ff1182a1d0e0393c8cedc2743))

## [0.2.0](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.1.1...v0.2.0) (2025-12-02)


### ⚠ BREAKING CHANGES

* use 'dev.pcvolkmer.mv64e' for package and group ([#52](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/52))

### Code Refactoring

* use 'dev.pcvolkmer.mv64e' for package and group ([#52](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/52)) ([b13a0d4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b13a0d485b7d8d8d57228ee076343afb64c1fa29))

## [0.1.1](https://github.com/pcvolkmer/mv64e-onkostar-data/compare/v0.1.0...v0.1.1) (2025-12-01)


### Features

* add "Stützende molekulare Alterationen" ([7a782ff](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/7a782ffc5487c65b42721bb5c4738a3914869658))
* add access to property catalogue ([a10842d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a10842df0c9cd285c0e0c7330ab1a039b7818a1b))
* add basic mapping for dk_dnpm_therapielinie ([6834bbd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6834bbd181e3c53c143ac65a4c9b38cf4a3b277b))
* add care plan notes ([3119921](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3119921dddd33b887f7724a93ac5b7ee1521e66c))
* add catalogue for Immunhisto and PCR ([202fab9](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/202fab9b50e674074cb8a694fab59e043c12796a))
* add config option for tumor cell content method ([2d98d09](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/2d98d09b744659d18e2e28875e7c35b85dc030f1))
* add custom metadata request ([7a448c0](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/7a448c0f9156e1250a3e644044463da324a92a75))
* add display and system to diagnosis data ([6a3ee86](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6a3ee860b75327ffe42b7c89414f18f2df89a004))
* add display and system to patient data ([21739a0](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/21739a055d23617b50b49a20be3182a851ea043c))
* add display and system to prozedur data ([673d89f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/673d89f5e2c99f780910ba7aa98c580ae06c0413))
* add Evidenzlevel ([070ac3c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/070ac3c2ab39adbd69fb7dcfc6731581c4af8486))
* add family member histories ([be1bbec](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/be1bbec44b521bf4fef6561fe7dde1222228f8f9))
* add genetic counseling recommendation ([798729b](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/798729b874973f9cfaeef28fd5dffd7511218405))
* add germline diagnosis codes ([ed1d6a9](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/ed1d6a9daba77fac39b044c185b1a0c087e2bbbb))
* add Histologie and related specimens ([4f82993](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4f82993431aa7e8a4215c1551cfa91b01c3cdf28))
* add histologies of type sequencing to NGS reports ([#32](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/32)) ([3379121](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/33791211accad3983cc9c91a58ef983298a469a3))
* add initial support for recommendations ([1ab33de](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1ab33de3f88415f949c4a5fc725a0f3744b8af31))
* add initial Therapieplan support ([a24855e](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a24855ec7a4f6cfaf4b10bf6a6592c3a0564770b))
* add JSON medication mapper ([cab0fdd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/cab0fdd3775a5d7fb933cb79c7e6c64d109a7631))
* add JSON to medication mapping for Einzelempfehlung ([4841aae](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4841aae3e749cbe90d8c9c77f6c9b98554ada6bc))
* add mapping for KPA prozeduren ([01f8565](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/01f8565c612246827846f0b6076bcd8e08fad6ce))
* add medication to Therapielinie ([a249c29](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a249c2930ada76781db2c60a648bb9f26465bcaf))
* add missing entries for therapies ([55ccf8c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/55ccf8c87655606b2e89f529329774cfa7bb9845))
* add model project consent to mv metadata ([a6ba6c5](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a6ba6c54e2b60d7fccbd5fb3a4668ee3bc67e06a))
* add MSI mapping as far as possible ([0984334](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/09843349d9596429d77cb62e8edd4917247ea4d7))
* add MTB episodes of care ([1e09495](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1e09495d41f8e79f2fe789e955e8f1e0cd512dc4))
* add patient mapper ([f0ce22d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f0ce22da2f50e1a6587d8503900293d86895a261))
* add performance status mapping ([6f59bf7](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6f59bf767a92f57a328ecbc4a32dc0e3572ab6bf))
* add performance status to Mtb data ([e848752](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e848752e45ebba80290104968f8af9720e9fdba9))
* add project model consent ([fa24991](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/fa24991c9912b00180b435bb40ca21f058d00ed1))
* add recommendationsMissingReason and noSequencingPerformedReason ([111b96e](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/111b96ee50ee9b1748bf1965eca91abddc1e7065))
* add selection by patient id and tumor id ([3c9ecaa](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3c9ecaa4d7ebf4fadcfa230eeddbd716be934f38))
* add specimens related to Vorbefunde ([37c553a](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/37c553a34e602261749330588bb4c222e693a61c))
* add subform catalogues for KPA ([690273f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/690273f94ff459ab682103b9c363c9348a2dc52b))
* add therapielinie to Mtb data ([bd3b5ae](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/bd3b5aeda1dcf9419c0a0953cbcbb3255efce7e2))
* add tumor staging mapping ([4450c01](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/4450c01a17da96bf0ebd911363c9804bcc31f051))
* add Tumor-Proben ([60cbb0f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/60cbb0ff8ac4160c215329bccd3c63561e09c326))
* add util method to create patient reference ([684c866](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/684c866b97625269bf91d5d4e32da0814e0aeccc))
* add version and display to Histologie ([f9e5e8c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f9e5e8c2eb700fc938a2b9e0df0c60bb3aa8b72d))
* add Vorbefunde mapper ([21ce6f3](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/21ce6f31853563d2f27e959c2ed04e99f6e0645d))
* additional mapping in TherapieplanDataMapper ([5692dfb](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5692dfbdc7f48dc4744da5dd51799e70398a6152))
* case and patient id must not be null or blank ([#24](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/24)) ([146245f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/146245f5e5a2f1a688d8a4e43d38b8680f48923d))
* clean utf8 strings ([#16](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/16)) ([294ba09](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/294ba0933d39a0eaac533adba353f5e528a38c26))
* common implementation for all subform data catalogues ([45303dc](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/45303dc8e02707893d52df9981639728198ce7b0))
* distinct non-null values in getByParentId ([#30](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/30)) ([b5693fd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b5693fd018ebcd25af1611fec1bd8dff4ef51c15))
* enhance health insurance export ([e9ef03f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e9ef03f791b04c223082d6fff0ce810c72a8bf86))
* extract mv consent from DNPM ConsentMVVerlauf ([48662e9](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/48662e9c6808d4a148d9c8ee5bfa8f6b150bb595))
* filter alterations references by related specimens ([0dba2c7](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/0dba2c7235d55b3f2ddbf331ee89dc93e9c4bbec))
* filter incomplete variants ([#42](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/42)) ([898ffb6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/898ffb622f4f438804270fd9d072f1301c06fac6))
* further data mappings for NGS reports ([1c0558c](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1c0558c29afa33fed1ccbb5d9cba777f914f8ff9))
* get date from care plan ([#35](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/35)) ([64d5587](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/64d5587a17a631140aa8fc8d970699713347edc8))
* get MolekulargenetikCatalogues by patient id ([#2](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/2)) ([76615dd](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/76615ddceaab2e36670a14514cc3143196a10d2f))
* initial support for NGS reports ([433dbbc](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/433dbbc18851a3f84f676e9f906122f7ba278e26))
* load both - patient and patient info from KPA ([e066fc4](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e066fc437706e14d4ce12746a3f2b982e0e20066))
* make item filter optional ([feafc65](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/feafc655298c7f9296a817d2144ec75228a078c9))
* prefer ensemblid from form ([#40](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/40)) ([798ac77](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/798ac77ae77380d656d9e683bc5bbf74ff5a060c))
* require radio button checked to extract medication recommendations ([73526f2](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/73526f296e2b2861e324f786faab38b9248d4893))
* run closure if value is not null ([#29](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/29)) ([6d2bf67](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/6d2bf678422cbace0d892ab41bfbe61586694fc5))
* set to required value Bioinformatics by default ([8586b5d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/8586b5dd396fe83ac2b7f786d5cb2ed16781d302))
* skip unknown vorbefunde ([#11](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/11)) ([f2f46a6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f2f46a6a2704baa62dc39f4665b42c7081c1b9e0))
* support for multiple choice fields ([87396e6](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/87396e692eb28195bd755d0e7a68694d31aeee78))
* use database id instead of einsendenummer ([3d52004](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3d520042cbeaf3d0c143a962f351cf0a18087a07))
* use patient id, not patients database id ([3e5c2cb](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/3e5c2cbb80d1875afc8cbc2e265470468b05d032))
* use Tumorzellgehalt between 0.0 and 1.0 ([5346798](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5346798caf25e1b001aa6c259bd420b42596c9a1))
* vorbefunde without reason(id) ([#14](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/14)) ([f3154eb](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f3154eb48d6dca83521ddcb17089026b82ee9d98))


### Bug Fixes

* add some filters and cleanups ([94878fa](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/94878fa7fe930c379c59ac4df0f216bbb1f53aeb))
* ambiguous column id ([e8d4b36](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e8d4b36d1351e6a681ab5bdcdf7cd2d3a01655d1))
* change column name to 'hauptprozedur_id' ([db49d89](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/db49d89f59561d4012f5fd49a4a0cb6a02f293c3))
* column name for therapy line ([e15457d](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/e15457d2af85bc2f755bac962afeb2430d117f79))
* database column names ([47449bb](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/47449bbaa367f0d5b3a6ae93c7c6011026b9f568))
* date alignment for different time zones ([bdf4bb0](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/bdf4bb0e23d4a1b59e73ccd8029205bc3b62c4ea))
* do not include empty tumor cell content value ([#48](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/48)) ([c210bca](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c210bcaa931ad11ea642e4b0e21046ad538fb158))
* do not use empty therapy line value ([#9](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/9)) ([0b49218](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/0b492189b9f1eeefb9989c7b07e47b13ee8748b0))
* DOI publication id pattern ([f58022f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/f58022f614805b92ec8e44e4e2274ab9bb067a19))
* filter procedures without valid dates ([#36](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/36)) ([a79bbe3](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/a79bbe361171d93bba6bdae4573f2f9b4a142aac))
* ignore refs if not set ([#8](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/8)) ([b91fffe](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/b91fffe5a0ff38ce6c2e21765c814c3b4819ad0d))
* issues in README.md status table ([bc11715](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/bc11715c4ffb043a6fd9dd495e9dc5f96ea1fc8c))
* missing sample date ([#44](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/44)) ([624e400](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/624e400527c73d4f13d33f689bba7a3dd597f5c0))
* NPE if evidenzlevel publication is null ([#33](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/33)) ([2b36df1](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/2b36df1930d69004477c06b9d5edca0186895abb))
* possible NPE if date is null in database ([#34](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/34)) ([5d8de4e](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5d8de4e1651b170416e909b0e397bddad98200c0))
* possible npe if gender coding value not set ([#38](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/38)) ([5568566](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/5568566aca47ed1326ccc69f6c98aabe3f2c7bd3))
* possible NPE if no notes given ([c88f36f](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c88f36f2ab08d923ae7bd66fe15ed5c2ca4b92f1))
* references to patients ([5121768](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/51217688aa7790a2f5b80d90e381c29d8622bf6c))
* return empty list if nothing available by parent id ([#13](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/13)) ([c6d8789](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/c6d8789df8ea783182e695eb87e0a089d98aedaf))
* usage of basedOn and reason ([1b93e85](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/1b93e852c51b1a27ef835932d3c79901d15d3140))
* use correct reason id ([#15](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/15)) ([afeeb79](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/afeeb792ddaef9fb5d5261e4f7518981556ca758))
* use onkostar provided commons-csv version ([#5](https://github.com/pcvolkmer/mv64e-onkostar-data/issues/5)) ([049acda](https://github.com/pcvolkmer/mv64e-onkostar-data/commit/049acda04d189579195b99a8fc8d1938745aa8dc))
