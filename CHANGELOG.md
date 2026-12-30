# rimfrost-service-team changelog

Changelog of rimfrost-service-team.

## 1.1.0 (2026-12-28)

### Features

-  lägg till dep-check workflow för interna beroenden ([b437f](https://github.com/Forsakringskassan/rimfrost-service-team/commit/b437fb2fc84944f) Ulf Slunga)  

### Dependency updates

- update forsakringskassan/.github digest to 28e041c ([0c32f](https://github.com/Forsakringskassan/rimfrost-service-team/commit/0c32f4e0c37eeb0) renovate[bot])  
## 1.0.0 (2026-12-17)

### Breaking changes

-  bump team-openapi to 0.3.0 and replace GET /individ/{idTyp}/{idVarde}/team with POST /individ/team reading individ Idtyp from the body (FKPOC-1611) ([78e51](https://github.com/Forsakringskassan/rimfrost-service-team/commit/78e51e7a89e8ae6) LisaWedin_Ductus)  

### Features

-  bump team-openapi to 0.3.0 and replace GET /individ/{idTyp}/{idVarde}/team with POST /individ/team reading individ Idtyp from the body (FKPOC-1611) ([78e51](https://github.com/Forsakringskassan/rimfrost-service-team/commit/78e51e7a89e8ae6) LisaWedin_Ductus)  

### Bug Fixes

-  åtgärda review-kommentarer (FKPOC-1611) ([6be11](https://github.com/Forsakringskassan/rimfrost-service-team/commit/6be11394472dd72) LisaWedin_Ductus)  

### Dependency updates

- update forsakringskassan/.github digest to 1c8b290 ([17145](https://github.com/Forsakringskassan/rimfrost-service-team/commit/17145beedba489b) renovate[bot])  
### Other changes

**FKPOC-1611: Validera request via genererade annoteringar istället för manuell null-kontroll**

* Indexera team-openapi-jaxrs-spec (quarkus.index-dependency) så att @Valid/@NotNull 
* i de genererade klasserna tillämpas, och ta bort den manuella null-kontrollen. 

[402d7](https://github.com/Forsakringskassan/rimfrost-service-team/commit/402d7741778581a) LisaWedin_Ductus *2026-12-17 13:48:35*

**Update src/main/java/se/fk/github/rimfrost/team/TeamController.java**

* Co-authored-by: larpersso &lt;254442132+larpersso@users.noreply.github.com&gt; 

[37798](https://github.com/Forsakringskassan/rimfrost-service-team/commit/377981ad64ace9b) LisaWedin-Ductus *2026-12-17 13:45:59*

**Update src/main/java/se/fk/github/rimfrost/team/TeamController.java**

* Co-authored-by: larpersso &lt;254442132+larpersso@users.noreply.github.com&gt; 

[cf217](https://github.com/Forsakringskassan/rimfrost-service-team/commit/cf2171c01ce7494) LisaWedin-Ductus *2026-12-17 13:45:52*


## rimfrost-1_3 (2026-11-07)

### Dependency updates

- update forsakringskassan/.github digest to cbc0db8 ([390cf](https://github.com/Forsakringskassan/rimfrost-service-team/commit/390cff1880c5acc) renovate[bot])  
## 0.1.3 (2026-11-03)

### Bug Fixes

-  update workflow permissions and pin to latest shared workflow SHA ([6bc06](https://github.com/Forsakringskassan/rimfrost-service-team/commit/6bc065c198b6546) Ulf Slunga)  

## 0.1.2 (2026-11-02)

### Bug Fixes

-  trigger CI ([c69e1](https://github.com/Forsakringskassan/rimfrost-service-team/commit/c69e1cfa221adbf) Ulf Slunga)  

## 0.1.1 (2026-10-30)

### Bug Fixes

-  update to new openapi version ([ad678](https://github.com/Forsakringskassan/rimfrost-service-team/commit/ad6783b6722cf75) Nils Elveros)  

### Dependency updates

- update forsakringskassan/.github digest to cbd74f1 ([d8b5e](https://github.com/Forsakringskassan/rimfrost-service-team/commit/d8b5e4617a6ffd0) renovate[bot])  
- pin forsakringskassan/.github action to bfb01f7 ([f7079](https://github.com/Forsakringskassan/rimfrost-service-team/commit/f70792f13780de0) renovate[bot])  
- add renovate.json ([d7ce9](https://github.com/Forsakringskassan/rimfrost-service-team/commit/d7ce98e05e784f0) renovate[bot])  
## rimfrost-1_2 (2026-09-02)

## 0.1.0 (2026-09-01)

### Features

-  adds published openapi endpoint to repo ([79e02](https://github.com/Forsakringskassan/rimfrost-service-team/commit/79e0260dccf584c) LisaWedin_Ductus)  
-  Add Behorighet model and hardcoded test data ([44cc8](https://github.com/Forsakringskassan/rimfrost-service-team/commit/44cc86c2e8992a6) LisaWedin_Ductus)  

### Bug Fixes

-  change to return false instead of null if handlaggare not found ([cce22](https://github.com/Forsakringskassan/rimfrost-service-team/commit/cce22d1dbceb3e3) Nils Elveros)  
-  update the service with the endpount hasSidPermission ([0468a](https://github.com/Forsakringskassan/rimfrost-service-team/commit/0468ae7ea13cfc4) Nils Elveros)  
-  Remove duplicate Behorighet enum, use generated model directly ([19e8f](https://github.com/Forsakringskassan/rimfrost-service-team/commit/19e8f82c39a23f6) LisaWedin_Ductus)  
-  Handle null idTyp/idVarde in BehorighetStub and deduplicate identity check ([513aa](https://github.com/Forsakringskassan/rimfrost-service-team/commit/513aa21c496901e) LisaWedin_Ductus)  

## 0.0.4 (2026-08-19)

### Bug Fixes

-  bump team-openapi-jaxrs-spec to 0.0.2 with corrected package name ([9b5cf](https://github.com/Forsakringskassan/rimfrost-service-team/commit/9b5cfcccc0ee916) Ulf Slunga)  

## 0.0.3 (2026-08-18)

### Bug Fixes

-  Add quarkus-smallrye-health dependency for health endpoint ([acd23](https://github.com/Forsakringskassan/rimfrost-service-team/commit/acd23019de55302) Ulf Slunga)  

## 0.0.2 (2026-08-18)

### Bug Fixes

-  Parse idTyp as UUID before comparing to handle case-insensitive input ([ec661](https://github.com/Forsakringskassan/rimfrost-service-team/commit/ec6619f7d1f7b05) Ulf Slunga)  
-  Validate idTyp in getIndividTeam and align TYP_ID to HANDLAGGARE_ID ([b4cb3](https://github.com/Forsakringskassan/rimfrost-service-team/commit/b4cb393216d3b3d) Ulf Slunga)  

## 0.0.1 (2026-08-18)

### Bug Fixes

-  Implement hardcoded team data stub with tests ([8221b](https://github.com/Forsakringskassan/rimfrost-service-team/commit/8221ba15f56d1b2) Ulf Slunga)  
-  Add implementation plan for hardcoded team data stub ([2cae4](https://github.com/Forsakringskassan/rimfrost-service-team/commit/2cae4eb933515df) Ulf Slunga)  
-  Add requirements and populate README ([0fe3b](https://github.com/Forsakringskassan/rimfrost-service-team/commit/0fe3bccc4915edd) Ulf Slunga)  

### Other changes

**Add Maven wrapper scripts and GitHub server settings**


[a34c6](https://github.com/Forsakringskassan/rimfrost-service-team/commit/a34c6d3cd411613) Ulf Slunga *2026-08-14 07:23:14*

**Create maven-release.yaml**


[bd47c](https://github.com/Forsakringskassan/rimfrost-service-team/commit/bd47ce635db74f6) Ulf Slunga *2026-08-14 07:19:02*

**Create maven-ci.yaml**


[6a39a](https://github.com/Forsakringskassan/rimfrost-service-team/commit/6a39a9bdef061c2) Ulf Slunga *2026-08-14 07:18:24*

**Initial commit**


[9dc97](https://github.com/Forsakringskassan/rimfrost-service-team/commit/9dc973a1baf808b) Ulf Slunga *2026-08-14 06:57:36*


