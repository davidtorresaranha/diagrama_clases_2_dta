package org.lapaloma.dta;

import org.lapaloma.dta.dao.IMinisterioDAO;
import org.lapaloma.dta.dao.impl.MinisterioDaoJDBC;
import org.lapaloma.dta.vo.Ministerio;

public class AppPrincipal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IMinisterioDAO dao = new MinisterioDaoJDBC();
		
		Ministerio m = dao.obtenerMinisterioPorID(1);
		
		System.out.println("Proyecto Diagrama_Clases_2 configurado correctamente.");

	}

}
