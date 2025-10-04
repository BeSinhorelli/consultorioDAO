package ClassePaciente;

import java.util.Date;

public class Medicos {

    int id;
    String nome_med;
    String especialidade;
    Date data_nasc;
    char sexo;
    String fone;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_med() {
        return nome_med;
    }

    public void setNome_med(String nome_med) {
        this.nome_med = nome_med;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Date getDatanasc() {
        return data_nasc;
    }

    public void setDatanasc(Date datanasc) {
        this.data_nasc = datanasc;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char Sexo) {
        this.sexo = Sexo;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }

    public Medicos() {
    }

    public Medicos(int id, String nome_med, String especialidade, Date data_nasc, char sexo, String fone) {
        this.id = id;
        this.nome_med = nome_med;
        this.especialidade = especialidade;
        this.data_nasc = data_nasc;
        this.sexo = sexo;
        this.fone = fone;
    }

}
