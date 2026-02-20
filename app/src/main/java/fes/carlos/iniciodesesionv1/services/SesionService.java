package fes.carlos.iniciodesesionv1.services;

import java.util.Date;

import fes.carlos.iniciodesesionv1.models.InicioDeSesionModel;
import fes.carlos.iniciodesesionv1.models.TokenModel;

public class SesionService {
    //Simulación de consumir un servicio (Base de datos)
    public TokenModel iniciarSesion(InicioDeSesionModel inicioDeSesionModel){
        if(inicioDeSesionModel.getUsuario().equals("carlos@gmail.com")&& inicioDeSesionModel.getContrasena().equals("12345")){
            TokenModel tokenModel = new TokenModel("Token", new Date());
            return  tokenModel;
        }

        return null;
    }
}
