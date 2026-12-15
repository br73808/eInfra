package einfra.business.koordinimi;

import java.util.List;

import org.springframework.stereotype.Component;

import einfra.business.planifikimi.PunimDTO;

@Component("NentokesoriParaSiperfaqesorit")
public class NentokesoriParaSiperfaqesorit implements StrategjiRadhitjeje {

    @Override
    public boolean vlen(PunimDTO a, PunimDTO b) {
        return !a.getLloji().equals(b.getLloji());
    }

    @Override
    public List<PunimDTO> radhit(PunimDTO a, PunimDTO b) {
        if (a.getLloji().equals("NENTOKESOR")) {
            return List.of(a, b);
        }
        return List.of(b, a);
    }
}