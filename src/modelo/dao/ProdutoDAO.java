package modelo.dao;

import java.sql.*;
import java.util.*;
import modelo.entidades.*;

public class ProdutoDAO {
	public static void cadastrar(Produto p) {
		String sql = "INSERT INTO produto (produtoDesc, produtoPreco, produtoValidade) VALUES (?, ?, ?)";
		try (
			Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
		){
			pst.setString(1, p.getDescricao());
			pst.setDouble(2, p.getPreco());
			pst.setDate(3, new java.sql.Date(p.getValidade().getTime()));
			pst.executeUpdate();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static List<Produto> listar() throws Exception{
		String sql = "SELECT * FROM produto ORDER BY produtoDesc";
		try(
			Connection con = ConnectionFactory.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql);
		){
			List<Produto> produtos = new ArrayList<>();
			while (rs.next()) {
				Produto p = new Produto();
				p.setId(rs.getInt("produtoID"));
				p.setDescricao(rs.getString("produtoDesc"));
				p.setPreco(rs.getDouble("produtoPreco"));
				p.setValidade(new java.util.Date(rs.getDate("produtoValidade").getTime()));
				produtos.add(p);
			}
			return produtos;
		}
	}
	
	public static boolean editar(Produto p) throws Exception{
		String sql = "UPDATE produto SET produtoDesc = ?, produtoPreco = ?, produtoValidade = ? WHERE produtoID = ?";
		try(
			Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
		){
			pst.setString(1, p.getDescricao());
			pst.setDouble(2, p.getPreco());
			pst.setDate(3, new java.sql.Date(p.getValidade().getTime()));
			pst.setInt(4, p.getId());
			int resp = pst.executeUpdate();
			if (resp == 1) {
				return true;
			}
			return false;
		}
	}
	
	public static List<Produto> busca(String busca) throws Exception{
		String sql = "SELECT * FROM PRODUTO WHERE produtoDesc LIKE ? ORDER BY produtoDesc";
		try (
			Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
		){
			pst.setString(1, "%" + busca + "%");
			ResultSet rs = pst.executeQuery();
			List<Produto> produtos = new ArrayList<>();
			while (rs.next()) {
				Produto p = new Produto();
				p.setId(rs.getInt("produtoID"));
				p.setDescricao(rs.getString("produtoDesc"));
				p.setPreco(rs.getDouble("produtoPreco"));
				p.setValidade(new java.util.Date(rs.getDate("produtoValidade").getTime()));
				produtos.add(p);
			}
			return produtos;
		}
		
	}
	
	public static boolean excluir(int id) throws Exception{
		String sql = "DELETE FROM produto WHERE produtoID = ?";
		try(
			Connection con = ConnectionFactory.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);
		){
			pst.setInt(1, id);
			if (pst.executeUpdate() == 1) {
				return true;
			}
			return false;
		}
	}
}