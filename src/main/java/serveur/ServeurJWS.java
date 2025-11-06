package serveur;

import javax.xml.ws.Endpoint;
import service.Calculatrice;


public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8888/calculatrice";
        System.out.println("Publication du service sur : " + url + "?wsdl");
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Serveur démarré. Appuyez sur Ctrl+C pour arrêter.");
    }
}

