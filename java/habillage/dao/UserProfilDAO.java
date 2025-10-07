package habillage.dao;

import java.util.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import dao.DAOException;
import habillage.ProfilUser; 


public class UserProfilDAO implements dao.IDAO {

	public UserProfilDAO() {
	}

	
	public Object load(Connection conn, Object pk) {
		return null;
	}

	public void insert(Connection conn, Object obj) throws DAOException {
    }

	public void update(Connection conn, Object obj) throws DAOException {
    }

	public void delete(Connection conn, Object obj) throws DAOException {
    }

	
	public Vector findAll(Connection conn) throws DAOException {
    	Vector v = new Vector();
        try{
        	Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sqlFindAll);
            while(rs.next()){
            	ProfilUser p = new ProfilUser();
                p.set_cleProfil(rs.getInt("C_PROFIL")); 
                p.set_libelleCourt(rs.getString("LIB_C_PROFIL")); if(rs.wasNull()) p.set_libelleCourt("");
                p.set_libelleLong(rs.getString("DESCRIPTION")); if(rs.wasNull()) p.set_libelleLong("");
                p.set_filtre(rs.getInt("FILTRE"));
                if (p.get_filtre()==0) p.set_isFiltre(false);
                else p.set_isFiltre(true);
                if(rs.getInt("MODIF_STRUCT")==1) p.set_permetModif(true);
                else p.set_permetModif(false);
                if(rs.getInt("CREAT_STRUCT")==1) p.set_permetCreat(true);
                else p.set_permetCreat(false);
                if(rs.getInt("SUPPR_STRUCT")==1) p.set_permetSuppr(true);
                else p.set_permetSuppr(false);

                v.addElement(p);
            }
            rs.close();
            stmt.close();
        }
        catch(SQLException sqle){
        	commun.Log.error(this, "erreur dans findAll : "+sqle); 
            throw new DAOException(sqle.getMessage());
        }
        return v;
    }

	private static String sqlFindAll = CodeSQL.getString("UserProfilDAO.findAll"); 

}