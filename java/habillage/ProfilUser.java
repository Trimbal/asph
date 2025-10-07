package habillage;

import java.util.*;
import java.sql.Connection;
import habillage.dao.UserProfilDAO; 
import dao.DAOException;


public class ProfilUser {

	private int _cleProfil;
	private String _libelleCourt;
	private String _libelleLong; 
	private boolean _permetModif=false;
	private boolean _permetSuppr=false;
	private boolean _permetCreat=false;
	protected boolean _isFiltre=false;  
	private int _filtre;
	private int typFiltre;

    public int getTypFiltre() {
		return typFiltre;
	}

	public void setTypFiltre(int typFiltre) {
		this.typFiltre = typFiltre;
	}

	public static Vector get_listeProfil() {
		return _listeProfil;
	}

	public static void set_listeProfil(Vector _listeProfil) {
		ProfilUser._listeProfil = _listeProfil;
	}

	protected static Vector _listeProfil;

	public ProfilUser() {
	}
	
    public static void creerListeProfil(Connection conn){
    	try{
        	if(_listeProfil==null){
	    		UserProfilDAO upDAO = new UserProfilDAO();
	    		_listeProfil = upDAO.findAll(conn);
	    		upDAO = null;
        	}
        }
        catch(Exception e){
        	commun.Log.error("erreur dans creerListeProfil : "+e);
        }
    }

    public void setListeProfil(Vector listeProfil){
    	_listeProfil = listeProfil;
    }

    public static Vector getListeProfil(Connection conn){
        if (_listeProfil==null){
        	creerListeProfil(conn);
        }
        else{
           if (_listeProfil.size()==0){ 
        	   creerListeProfil(conn);
           }
        }
    	return _listeProfil;
    }
    
    public static Vector getListeProfil(){
    	return _listeProfil;
    }

	public int get_cleProfil() {
		return _cleProfil;
	}

	public void set_cleProfil(int profil) {
		_cleProfil = profil;
	}

	public String get_libelleCourt() {
		return _libelleCourt;
	}

	public void set_libelleCourt(String court) {
		_libelleCourt = court;
	}

	public String get_libelleLong() {
		return _libelleLong;
	}

	public void set_libelleLong(String long1) {
		_libelleLong = long1;
	}

	public boolean is_permetCreat() {
		return _permetCreat;
	}

	public void set_permetCreat(boolean creat) {
		_permetCreat = creat;
	}

	public boolean is_permetModif() {
		return _permetModif;
	}

	public void set_permetModif(boolean modif) {
		_permetModif = modif;
	}

	public boolean is_permetSuppr() {
		return _permetSuppr;
	}

	public void set_permetSuppr(boolean suppr) {
		_permetSuppr = suppr;
	}

	public int get_filtre() {
		return _filtre;
	}

	public void set_filtre(int _filtre) {
		this._filtre = _filtre;
	}

	public boolean is_isFiltre() {
		return _isFiltre;
	}

	public void set_isFiltre(boolean filtre) {
		_isFiltre = filtre;
	}
 
}