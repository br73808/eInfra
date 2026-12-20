# eInfra

Sistem elektronik për menaxhimin dhe koordinimin e punimeve infrastrukturore.

## Tabela e përgjegjësive

Të gjitha paketat e backend-it janë nën paketën rrënjë `einfra`.

| Anëtari | Moduli | Paketat | Klasat |
|---|---|---|---|
| Bledi Ramadani | Planifikimi i Punimeve | `presentation.planifikimi` | PunimController |
| | | `business.planifikimi` | PunimService, PlanifikimiFacade, PunimFactory, PunimDTO |
| | | `data.planifikimi` | Punim, PunimNentokesor, PunimSiperfaqesor, Institucion, Rruge, SegmentRruge, StatusiPunimit, LlojiInstitucionit, PunimRepository, SegmentRrugeRepository, InstitucionRepository |
| | | `frontend/src/planifikimi` | FormaPunimit.jsx, ListaPunimeve.jsx |
| Aulon Murtezi | Koordinimi dhe Konfliktet | `presentation.koordinimi` | KoordinimController, RregullController, NjoftimController |
| | | `business.koordinimi` | KoordinimService, RregullService, NjoftimService, StrategjiRadhitjeje, NentokesoriParaSiperfaqesorit, MeIHershmiIPari, KonfliktDTO, NjoftimDTO, RregullDTO |
| | | `data.koordinimi` | Konflikt, Koordinator, Njoftim, RregullPrioriteti, StatusiKonfliktit, KonfliktRepository, KoordinatorRepository, NjoftimRepository, RregullPrioritetiRepository |
| | | `frontend/src/koordinimi` | PaneliKoordinatorit.jsx, Njoftimet.jsx, Rregullat.jsx |
| Të dy (e përbashkët) | Skeleti, konfigurimi, autentifikimi | `einfra`, `perbashket` | EInfraApplication, CorsConfig, TrajtuesiGabimeve, Perdorues, Roli, PerdoruesRepository, KycjaDTO, KycjaService, KycjaController, PerdoruesDTO, PerdoruesService, PerdoruesController |
| | | `resources` | application.properties, data.sql |
| | | `frontend/src`, `frontend/src/perbashket` | main.jsx, App.jsx, index.css, api.js, Kycja.jsx, Perdoruesit.jsx |