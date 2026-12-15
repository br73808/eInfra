package einfra.business.koordinimi;

import java.util.List;

import org.springframework.stereotype.Component;

import einfra.business.planifikimi.PunimDTO;

@Component("MeIHershmiIPari")
public class MeIHershmiIPari implements StrategjiRadhitjeje {

    @Override
    public boolean vlen(PunimDTO a, PunimDTO b) {
        return true;
    }

    @Override
    public List<PunimDTO> radhit(PunimDTO a, PunimDTO b) {
        if (a.getDataFillimit().isAfter(b.getDataFillimit())) {
            return List.of(b, a);
        }
        return List.of(a, b);
    }
}