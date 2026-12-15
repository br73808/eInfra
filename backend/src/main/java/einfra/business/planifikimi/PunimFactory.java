package einfra.business.planifikimi;

import org.springframework.stereotype.Component;

import einfra.data.planifikimi.Punim;
import einfra.data.planifikimi.PunimNentokesor;
import einfra.data.planifikimi.PunimSiperfaqesor;

@Component
public class PunimFactory {

    public Punim krijo(PunimDTO te) {
        Punim punim;
        if (te.getLloji().equals("NENTOKESOR")){
            punim = krijoNentokesor(te);
        } else {
            punim = krijoSiperfaqesor(te);
        }

        punim.setPershkrimi(te.getPershkrimi());
        punim.setDataFillimit(te.getDataFillimit());
        punim.setDataPerfundimit(te.getDataPerfundimit());
        return punim;
    }

    private PunimNentokesor krijoNentokesor(PunimDTO te){
        PunimNentokesor punim = new PunimNentokesor();
        punim.setLlojiInstalimit(te.getLlojiInstalimit());
        punim.setThellesia(te.getThellesia());
        return punim;
    }

    private PunimSiperfaqesor krijoSiperfaqesor(PunimDTO te) {
        PunimSiperfaqesor punim = new PunimSiperfaqesor();
        punim.setLlojiShtreses(te.getLlojiShtreses());
        punim.setSiperfaqja(te.getSiperfaqja());
        return punim;
    }
}