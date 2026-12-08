// Jefferson Nascimento
package br.edu.ifsp.academia;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AlunoDAO {

    public void inserir(Aluno aluno) throws Exception {
        String sql = "INSERT INTO alunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";
        Connection con = Conexao.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, aluno.getNome());
        ps.setInt(2, aluno.getIdade());
        ps.setFloat(3, aluno.getPeso());
        ps.setFloat(4, aluno.getAltura());
        ps.setString(5, aluno.getObjetivo());
        ps.executeUpdate();
        ps.close();
        con.close();
    }
}
