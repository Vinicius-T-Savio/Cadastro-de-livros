package service;
import service.Livro;
import connection.BancoLivros;
import java.sql.*;

import javax.swing.JOptionPane;

import java.io.*;
public class LivroService {
	private BancoLivros bankL;
	public Livro livro;
	private String msg;
	private PreparedStatement ps; 
	private ResultSet rs;
	private String sql;
	public LivroService() {
		bankL = new BancoLivros();
		livro = new Livro();
	}
	/*
	 * Método de busca que ainda vou implementar
	 * */
	public boolean localizar() {
		sql = "select * from livros where id_livro = ?";
		try {
			if(bankL.getCon()) {
			ps = bankL.con.prepareStatement(sql);
			ps.setInt(1,livro.getCodigo());
			rs = ps.executeQuery();
			rs.next();
					livro.setCodigo(rs.getInt(1));
					livro.setTitulo(rs.getString(2));
					livro.setGenero(rs.getString(3));
					livro.setAutor(rs.getString(4));
					livro.setEditora(rs.getString(5));
					livro.setdataCompra("" + rs.getString(6));
			}
			return true;
		}
		catch(SQLException e) {
			return false;	
		}
	}
	
	public String inserirLivro() {
		msg = "Livro inserido com sucesso!";
		if(bankL.getCon()) {
			try {
				sql = "INSERT INTO Livros(id_livro, titulo, genero, autor, editora, data_compra) VALUES(?, ?, ?, ?, ?, ?)";
				ps = bankL.con.prepareStatement(sql);
				ps.setInt(1, livro.getCodigo());
				ps.setString(2, livro.getTitulo());
				ps.setString(3, livro.getGenero());
				ps.setString(4, livro.getAutor());
				ps.setString(5, livro.getEditora());
				ps.setString(6, livro.getdataCompra());
				ps.execute();
				ps.close();
				}catch(SQLException e) {
				return "Não há conexao no banco de dados!";
			}
		}
		return msg;
	}
	
	public String atualizarLivro() {
		msg = "Livro atualizado com sucesso!";
		if(bankL.getCon()) {
			try {
				sql = "UPDATE livros set titulo = ?, set genero = ?, set autor = ?, set editora = ?, set data_compra = ? WHERE id_livro = ?";
				ps = bankL.con.prepareStatement(sql);
				ps.setString(1, livro.getTitulo());
				ps.setString(2, livro.getGenero());
				ps.setString(3, livro.getAutor());
				ps.setString(4, livro.getEditora());
				ps.setString(5, livro.getdataCompra());
				ps.setInt(6, livro.getCodigo());
				ps.execute();
				ps.close();
			}catch(SQLException e) {
				return "Não há conexao no banco de dados!";
			}
		}
		return msg;
	}
	
	public String deletarLivro() {
		msg = "Livro excluido com sucesso!";
		if(bankL.getCon()) {
			try {
				sql = "Delete from Livros where titulo = ?";
				ps = bankL.con.prepareStatement(sql);
				ps.setString(1, livro.getTitulo());
				ps.execute();
				ps.close();
			}catch(SQLException e) {
				return "Não há conexao no banco de dados!";
			}
		}
		return msg;
	}
}
