/***********************************************************************
 * Module:  TypFiliationDAO.java
 * Author:  scourtial
 * Purpose: Defines the Class TypAdhDAO
 ***********************************************************************/

package habillage.dao;

import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

import packageSIREDO.EtabRech;
import dao.DAOException;
import habillage.IdentRepStruct;
import habillage.ProfilUser;
import habillage.Proprietes;
//import repStruct.Struct;



public class UserDAO implements dao.IDAO {

	public UserDAO() {
	}

	
	public Object load(Connection conn, Object pk) {
		// non implementee : l'objet TypFiliation est construit en meme temps que la structMere
		return null;
	}
	
	
	
	public void load(Connection conn, IdentRepStruct ident) throws Exception{
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlLoadUser);
            stmt.setString(1, ident.get_login());
            stmt.setString(2, ident.get_password());
            ResultSet rs = stmt.executeQuery(); 
            
            if(rs.next()){
            	System.out.println("Requête de vérification du login/password => ok");
            	ident.set_isAuth(true);
            	ident.set_filtre(rs.getString("FILTRE1"));if (rs.wasNull()) ident.set_filtre("");
            	ident.set_nom(rs.getString("NOM"));if (rs.wasNull()) ident.set_nom("");
            	ident.set_prenom(rs.getString("PRENOM"));if (rs.wasNull()) ident.set_prenom("");
            	ident.set_email(rs.getString("EMAIL"));if (rs.wasNull()) ident.set_email("");
            	ident.set_tel(rs.getString("TEL"));if (rs.wasNull()) ident.set_tel("");
            	ident.set_fax(rs.getString("FAX"));if (rs.wasNull()) ident.set_fax("");
            	ident.set_ville(rs.getString("VILLE"));if (rs.wasNull()) ident.set_ville("");
            	ident.set_cPostal(rs.getString("C_POSTAL"));if (rs.wasNull()) ident.set_cPostal("");
            	ident.set_adresse(rs.getString("ADRESSE"));if (rs.wasNull()) ident.set_adresse("");
            	ident.set_ville(rs.getString("VILLE"));if (rs.wasNull()) ident.set_ville("");
            	ident.set_cTypFiltre(rs.getInt("C_TYP_FILTRE"));if (rs.wasNull()) ident.set_cTypFiltre(0);
            	ident.setCpt(rs.getInt("cpt"));if (rs.wasNull()) ident.setCpt(0);
            	ident.setDate_conn(rs.getDate("date_conn"));
            	ident.setHours(rs.getLong("h"));if (rs.wasNull()) ident.setHours(3);
            	if(ident.get_cTypFiltre()!=0) ident.set_isFiltre(true);
            	
            	ProfilUser p = new ProfilUser();
                p.set_cleProfil(rs.getInt("C_PROFIL")); 
                p.set_libelleCourt(rs.getString("LIB_C_PROFIL")); if(rs.wasNull()) p.set_libelleCourt("");
                p.set_libelleLong(rs.getString("DESCRIPTION")); if(rs.wasNull()) p.set_libelleLong("");
                p.set_filtre(rs.getInt("FILTRE2"));
                if (p.get_filtre()==0) p.set_isFiltre(false);
                else p.set_isFiltre(true);
                if(rs.getInt("MODIF_STRUCT")==1) p.set_permetModif(true);
                else p.set_permetModif(false);
                if(rs.getInt("CREAT_STRUCT")==1) p.set_permetCreat(true);
                else p.set_permetCreat(false);
                if(rs.getInt("SUPPR_STRUCT")==1) p.set_permetSuppr(true);
                else p.set_permetSuppr(false);

                ident.set_profil(p);
                
            } 
            rs.close();
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "erreur dans load : "+e);
		}
	}
	
/**
 *
 */
	
	public void loadAvecLoginSlt(Connection conn, IdentRepStruct ident) throws Exception{
		String wsigle="";
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlLoadUserAvecLoginSlt);
            stmt.setString(1, ident.get_login());
            ResultSet rs = stmt.executeQuery();
            EtabRech et=new EtabRech();
            
            
            if(rs.next()){
               	ident.set_nom(rs.getString("NOM"));if (rs.wasNull()) ident.set_nom("");
            	ident.set_prenom(rs.getString("PRENOM"));if (rs.wasNull()) ident.set_prenom("");
            	wsigle=rs.getString("SIGLE");if (rs.wasNull()) wsigle="Admin";
            } 
            et.setSigle(wsigle);
            ident.setEt(et);
            et=null;
            rs.close();
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "UserDAO  - erreur dans loadAvecLoginSlt : "+e);
		}
	}
	
	
	public void majUser(Connection conn, IdentRepStruct ident) throws Exception{
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlUpdateUser);
			stmt.setString(1, ident.get_nom());
			stmt.setString(2, ident.get_prenom());
			stmt.setString(3, ident.get_email());
			stmt.setString(4, ident.get_tel());
			stmt.setString(5, ident.get_fax());
			stmt.setString(6, ident.get_adresse());
			stmt.setString(7, ident.get_cPostal());
			stmt.setString(8, ident.get_ville());
			stmt.setString(9, ident.get_login().toUpperCase());
            stmt.setString(10, ident.get_login().toUpperCase());
            stmt.executeUpdate(); 
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "erreur dans majUser : "+e);
			throw new Exception();
		}
	}
	

	public void majCptIncrement(Connection conn, IdentRepStruct ident) throws Exception{
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlUpdateCptIncrement);
			stmt.setString(1, ident.get_login().toUpperCase());
			stmt.executeUpdate(); 
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "erreur dans majCptIncrement : "+e);
			throw new Exception();
		}
	}
	
	public void majCptZero(Connection conn, IdentRepStruct ident) throws Exception{
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlUpdateCptZero);
			stmt.setString(1, ident.get_login().toUpperCase());
			stmt.executeUpdate(); 
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "erreur dans majCptZero : "+e);
			throw new Exception();
		}
	}
	
	
	
	public void majPwdUser(Connection conn,String login, String pwd) throws Exception{
		try{ 
			PreparedStatement stmt = conn.prepareStatement(sqlUpdateMdpUser);
			stmt.setString(1, pwd);
			System.out.println("pwd "+pwd);
			stmt.setString(2, login);
            stmt.executeUpdate(); 
            stmt.close();
		}catch(Exception e){
			commun.Log.error(this, "erreur dans majPwdUser : "+e);
			throw new Exception();
		}
	}
	
	/**
	 * 
	 * @param conn - java.sql.Connection. Connexion active à la base de données.
	 * @param ident
	 * @throws DAOException
	 */
	public void insertConnexion(Connection conn, IdentRepStruct ident) throws DAOException {
    	try{
        	PreparedStatement stmt = conn.prepareStatement(sqlInsertConnexion);
        	stmt.setString(1, ident.get_adrIP());
            stmt.setString(2, ident.get_login().toUpperCase());
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        }
        catch(SQLException sqle){
        	throw new DAOException("UserDAO:erreur insertConnexion : "+sqle.getMessage());
        }
        catch(Exception e) {
        	commun.Log.error(this, "erreur dans insert : "+e);
        }
    }
	
	 
	

	/** Non implementee, sans objet. */
	public void insert(Connection conn, Object obj) throws DAOException {
    }

	/** Non implementee, sans objet. */
	public void update(Connection conn, Object obj) throws DAOException {
    }

	/** Non implementee, sans objet. */
	public void delete(Connection conn, Object obj) throws DAOException {
    }

	
	public Vector findAll(Connection conn) throws DAOException {
    	return null;
    }  
	
	private static String sqlLoadUser = CodeSQL.getString("UserDAO.loadUser1")+CodeSQL.getString("UserDAO.loadUser2");
	private static String sqlLoadUserAvecLoginSlt = CodeSQL.getString("UserDAO.loadUser3")+CodeSQL.getString("UserDAO.loadUser4");
	private static String sqlInsertConnexion= CodeSQL.getString("UserDAO.insertConnexion");
	private static String sqlUpdateUser=CodeSQL.getString("UserDAO.updateUser");
	private static String sqlUpdateCptIncrement=CodeSQL.getString("UserDAO.updateCptIncrement");
	private static String sqlUpdateCptZero=CodeSQL.getString("UserDAO.updateCptZero");
	private static String sqlUpdateMdpUser=CodeSQL.getString("UserDAO.updateMdpUser");
}