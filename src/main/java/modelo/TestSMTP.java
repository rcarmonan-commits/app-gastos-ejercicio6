package modelo;

public class TestSMTP {
    public static void main(String[] args) {
        CRUDConfiguracionSMTP crud = new CRUDConfiguracionSMTP();
        ConfiguracionSMTP config = crud.obtenerConfiguracion();
        if (config != null) {
            System.out.println("SMTP Host: " + config.getHost());
            System.out.println("SMTP Puerto: " + config.getPuerto());
            System.out.println("SMTP Usuario: " + config.getUsuario());
            System.out.println("SMTP Clave: " + config.getClave());
        } else {
            System.out.println("No SMTP config found in DB!");
        }
    }
}
