package einfra.business.koordinimi;

import java.util.List;

import einfra.business.planifikimi.PunimDTO;

public interface StrategjiRadhitjeje {

    boolean vlen(PunimDTO a, PunimDTO b);

    List<PunimDTO> radhit(PunimDTO a, PunimDTO b);
}