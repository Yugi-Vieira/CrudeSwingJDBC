package app;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.text.*;
import java.util.Date;
import java.util.List;

import modelo.dao.ProdutoDAO;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;

import modelo.entidades.Produto;

public class ListarProdutos extends JFrame{
	private static final long serialVersionUID = 1L;
	private CadastrarProduto telaCadastro;
	
	private JLabel lblBusca;
	private JTextField txtBusca;
	private JButton btnBuscar, btnNovo, btnEditar, btnExcluir, btnReset;
	
	private DefaultTableModel modelo;
	private JTable tLista;
	public ListarProdutos(){
		lblBusca = new JLabel("Busca");
		txtBusca = new JTextField(5);
		btnBuscar = new JButton("Buscar");
		btnNovo = new JButton("Novo");
		btnEditar = new JButton("Editar");
		btnExcluir = new JButton("Excluir");
		btnReset = new JButton("Reset");
		
		JPanel pBusca = new JPanel();
		pBusca.add(lblBusca); 
		pBusca.add(txtBusca); 
		pBusca.add(btnBuscar);
		pBusca.add(btnReset);
		
		modelo = new DefaultTableModel();
		modelo.addColumn("ID");
		modelo.addColumn("Descrição");
		modelo.addColumn("Preço");
		modelo.addColumn("Validade");
		tLista = new JTable(modelo);
		JScrollPane sp = new JScrollPane(tLista);
		add(sp, BorderLayout.CENTER);
		
		preencherTabela();
		
		JPanel pBotoes = new JPanel();
		pBotoes.add(btnNovo);
		pBotoes.add(btnEditar);
		pBotoes.add(btnExcluir);
		
		
		add(pBusca, BorderLayout.NORTH);
		
		add(pBotoes, BorderLayout.SOUTH);
		
		setTitle("Cadastro de Produtos");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
		
		Ouvinte ouv = new Ouvinte();
		btnNovo.addActionListener(ouv);
		btnEditar.addActionListener(ouv);
		btnBuscar.addActionListener(ouv);
		btnReset.addActionListener(ouv);
		btnExcluir.addActionListener(ouv);
	}
	
	public static void main(String args[]) {
		new ListarProdutos();
	}
	
	private class Ouvinte implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnNovo) {
				if (telaCadastro == null || !telaCadastro.isDisplayable()) {
					telaCadastro = new CadastrarProduto(ListarProdutos.this);
				} else {
					telaCadastro.setVisible(true);
				}
				setVisible(false);
			} else if (e.getSource() == btnEditar) {
				int linha = tLista.getSelectedRow();
				if (linha == -1) {
					JOptionPane.showMessageDialog(ListarProdutos.this, "Selecione um produto para editar");
				} else {
					Produto produto = new Produto();			
					produto.setId((int) tLista.getValueAt(linha, 0));
					produto.setDescricao((String) tLista.getValueAt(linha, 1));
					produto.setPreco((double) tLista.getValueAt(linha, 2));
					
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					String dataStr = (String) tLista.getValueAt(linha, 3);
					
					try {
						produto.setValidade(sdf.parse(dataStr));
					} catch (ParseException ex) {
						ex.printStackTrace();
					}
					
					new EditarProduto(ListarProdutos.this, produto);
					setVisible(false);
				}
			} else if (e.getSource() == btnBuscar) {
				String busca = txtBusca.getText();
				try {
					atualizarTabela(ProdutoDAO.busca(busca));
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(ListarProdutos.this, "Não foi possível exibir a busca");
				}
			} else if (e.getSource() == btnReset) {
				try {
					atualizarTabela(ProdutoDAO.busca(""));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			} else {
				int linha = tLista.getSelectedRow();
				if (linha == -1) {
					JOptionPane.showMessageDialog(ListarProdutos.this, "Selecione um produto para editar");
				} else {
					int opcao = JOptionPane.showConfirmDialog(
							ListarProdutos.this,
						    "Deseja realmente excluir este produto?",
						    "Confirmação",
						    JOptionPane.YES_NO_OPTION
					);
					if (opcao == JOptionPane.YES_OPTION) {
						try {
							if (ProdutoDAO.excluir((int)tLista.getValueAt(linha, 0))) {
								JOptionPane.showMessageDialog(ListarProdutos.this, "Produto excluído com sucesso");
								preencherTabela();
							} else {
								JOptionPane.showMessageDialog(ListarProdutos.this, "Não foi possível excluir produto");
							}
						} catch (Exception ex) {
							ex.printStackTrace();
						}
					}
					
				}
				
			}
		}
	}
	
	public void preencherTabela() {
		modelo.setRowCount(0);
		try {
			List<Produto> produtos = ProdutoDAO.listar();
			for (Produto p : produtos) {
				modelo.addRow(new Object[]{p.getId(), p.getDescricao(), p.getPreco(), new SimpleDateFormat("dd/MM/yyyy").format(p.getValidade())});
		    }
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void atualizarTabela(List<Produto> produtos) {
		modelo.setRowCount(0);
		for (Produto p : produtos) {
			modelo.addRow(new Object[]{p.getId(), p.getDescricao(), p.getPreco(), new SimpleDateFormat("dd/MM/yyyy").format(p.getValidade())});
		}
	}
}
