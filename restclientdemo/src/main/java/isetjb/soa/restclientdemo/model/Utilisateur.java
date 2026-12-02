package isetjb.soa.restclientdemo.model;

public class Utilisateur {

    private String login;
    private String pwd;
    private String mail;

    public Utilisateur() {
    }

    public Utilisateur(String login, String pwd, String mail) {
        this.login = login;
        this.pwd = pwd;
        this.mail = mail;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "login='" + login + '\'' +
                ", pwd='" + pwd + '\'' +
                ", mail='" + mail + '\'' +
                '}';
    }
}
