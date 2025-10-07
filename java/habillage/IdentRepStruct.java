package habillage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;

import packageSIREDO.EtabRech;
import packageSIREDO.PoolManager;
import habillage.dao.UserDAO;

public class IdentRepStruct{
	
	protected String  _login="";
	protected String  _password="";
	protected String  _nom="";
	protected String  _prenom="";
	protected String  _email="";
	protected String  _tel="";
	protected String  _fax="";
	protected String  _adresse="";
	protected String  _ville="";
	protected String  _cPostal="";
	protected String  _adrIP="";
	protected String  _filtre="";
	 
	protected boolean _isAuth=false;
	protected boolean _isFiltre=false;
	 
	protected int 	  _cTypFiltre=0;
	
	protected int cpt=0;
	
	protected long hours=0;
	
	protected Date date_conn;
	
	protected ProfilUser _profil;
	
	protected String  _nomPool="";
	private PoolManager _poolMng;

	
	protected EtabRech et; 

	
	// TODO : revoir gestion du pool
	public IdentRepStruct(){ 
		//_poolMng=PoolManager.getInstance();
		//_nomPool="poolRepGrandPublic";
		//_poolMng.createPool(_nomPool, Proprietes.getString("bdd.url"), Proprietes.getString("bdd.usernamePublic"), Proprietes.getString("bdd.password"), 10, 1, 5);
		_profil=new ProfilUser();
	}	

	public boolean is_isAuth() {
		return _isAuth;
	}

	public void set_isAuth(boolean auth) {
		_isAuth = auth;
	}

	public PoolManager get_poolMng() {
		return _poolMng;
	}

	public String get_nomPool() {
		return _nomPool;
	}

	public String get_adresse() {
		return _adresse;
	}

	public void set_adresse(String _adresse) {
		this._adresse = _adresse;
	}

	public String get_cPostal() {
		return _cPostal;
	}

	public void set_cPostal(String postal) {
		_cPostal = postal;
	}

	public String get_email() {
		return _email;
	}

	public void set_email(String _email) {
		this._email = _email;
	}

	public String get_fax() {
		return _fax;
	}

	public void set_fax(String _fax) {
		this._fax = _fax;
	}

	public String get_login() {
		return _login;
	}

	public void set_login(String _login) {
		this._login = _login;
	}

	public String get_nom() {
		return _nom;
	}

	public void set_nom(String _nom) {
		this._nom = _nom;
	}

	public String get_password() {
		return _password;
	}

	public void set_password(String _password) {
		this._password = _password;
	}

	public String get_prenom() {
		return _prenom;
	}

	public void set_prenom(String _prenom) {
		this._prenom = _prenom;
	}

	public String get_tel() {
		return _tel;
	}

	public void set_tel(String _tel) {
		this._tel = _tel;
	}

	public String get_ville() {
		return _ville;
	}

	public void set_ville(String _ville) {
		this._ville = _ville;
	}

	public void set_nomPool(String pool) {
		_nomPool = pool;
	}

	public String get_adrIP() {
		return _adrIP;
	}

	public void set_adrIP(String _adrip) {
		_adrIP = _adrip;
	}

	public int get_cTypFiltre() {
		return _cTypFiltre;
	}

	public void set_cTypFiltre(int typFiltre) {
		_cTypFiltre = typFiltre;
	}

	public String get_filtre() {
		return _filtre;
	}

	public void set_filtre(String _filtre) {
		this._filtre = _filtre;
	}

	// 
	public int getCpt() {
		return cpt;
	}

	public void setCpt(int cpt) {
		this.cpt = cpt;
	}

	public Date getDate_conn() {
		return date_conn;
	}

	public void setDate_conn(Date date_conn) {
		this.date_conn = date_conn;
	}


	public long getHours() {
		return hours;
	}

	public void setHours(long hours) {
		this.hours = hours;
	}


	public boolean is_isFiltre() {
		return _isFiltre;
	}

	public void set_isFiltre(boolean filtre) {
		_isFiltre = filtre;
	}

	public ProfilUser get_profil() {
		return _profil;
	}

	public void set_profil(ProfilUser _profil) {
		this._profil = _profil;
	}
	
	public EtabRech getEt() {
		return et;
	}

	public void setEt(EtabRech et) {
		this.et = et;
	}

	/**
	
	 */

	public void recupEtatCivilEtEtab(Connection conn,String login)
	{
		try {
			this.set_login(login);		
			UserDAO udao=new UserDAO();
			udao.loadAvecLoginSlt(conn, this);
		}
		catch (Exception e)
		{
			commun.Log.error("Erreur dans IdentRepStruct méthode recupEtatCivil "+e);
		}
		
	}
	
	public static void main(String[] args){
		boolean  aucuneErreur;
		try{
	 
	 	
			System.out.println("deb chargement");
		    aucuneErreur=true;	
			 Class.forName ("com.mysql.jdbc.Driver");
		   // Connection cx=DriverManager.getConnection
		   // ("jdbc:mysql://10.244.207.244:3306/PIA","upia","upia%");
			 Connection cx=DriverManager.getConnection
		   ("jdbc:mysql://dgesip-bdd-recherche:3306/PIA","upia","upiaprod2233");
		    System.out.println("OK");
		    cx.setAutoCommit(false);
		    cx.rollback(); 
		    cx.close();
		}
		catch (Exception e)
		{
			System.out.println("Erreur Connexion "+e);
		}
	}		
	
}
