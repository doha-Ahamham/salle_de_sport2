package ma.estk.sallesport.model;

public class Membres {
	private int idmembres;
	private String nom;
	private String prenom;
	private int age;
	private String telephone;
	private String email;
	private double poids;
	private String cne;
public Membres() {
	
}
public Membres(int idmembres, String nom, String prenom, int age, String telephone, String email, double poids, String cne) {
	this.idmembres=idmembres;
	this.nom=nom;
	this.prenom=prenom;
	this.age=age;
	this.telephone=telephone;
	this.email=email;
	this.poids=poids;
	this.cne=cne;
}
public int getIdmembres() {return idmembres;}
public void setIdmembres(int idmembres) {this.idmembres=idmembres;}

public String getNom() {return nom;}
public void setNom(String nom) {this.nom=nom;}

public String getPrenom() {return prenom;}
public void setPrenom(String prenom) {this.prenom=prenom;}

public int getAge() {return age;}
public void setAge(int age) {this.age=age;}

public String getTelephone() {return telephone;}
public void setTelephone(String telephone) {this.telephone=telephone;}

public String getEmail() {return email;}
public void setEmail(String email) {this.email=email;}

public double getPoids() {return poids;}
public void setPoids(double poids) {this.poids=poids;}

public String getCne() {return cne;}
public void setCne(String cne) {this.cne=cne;}





	

}
