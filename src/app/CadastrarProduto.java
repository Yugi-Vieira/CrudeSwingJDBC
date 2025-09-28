package app;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import modelo.dao.*;
import modelo.entidades.*;

public class CadastrarProduto extends JFrame {
	private static final long serialVersionUID = 1L;
	private ListarProdutos telaListar;
	private JLabel lblDesc, lblPreco, lblValidade;
	private JTextField txtDesc, txtPreco, txtValidade;
	private JButton btnCadastrar, btnCancelar;
	
	public CadastrarProduto(){
		lblDesc = new JLabel("Descrição:");
		lblPreco = new JLabel("Preço:");
		lblValidade = new JLabel("Validade:");
		
		txtDesc = new JTextField();
		txtPreco = new JTextField();
		txtValidade = new JTextField();
		
		btnCadastrar = new JButton("Cadastrar");
		btnCancelar = new JButton("Cancelar");
		
		JPanel pCampos = new JPanel(new GridLayout(3, 2));
		pCampos.add(lblDesc); pCampos.add(txtDesc);
		pCampos.add(lblPreco); pCampos.add(txtPreco);
		pCampos.add(lblValidade); pCampos.add(txtValidade);
		
		JPanel pBotoes = new JPanel();
		pBotoes.add(btnCadastrar); pBotoes.add(btnCancelar);
		
		add(pCampos, BorderLayout.NORTH);
		add(pBotoes, BorderLayout.SOUTH);
		
		setTitle("Cadastrar Produto");
		setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
		
		addWindowListener(new WindowAdapter(){
			@Override
			public void windowClosing(WindowEvent e) {
				setVisible(false);
				telaListar.setVisible(true);
			}
		});
		
		Ouvinte ouv = new Ouvinte();
		
		btnCancelar.addActionListener(ouv);
		btnCadastrar.addActionListener(ouv);
	}
	
	public CadastrarProduto(ListarProdutos frame){
		this();
		setLocationRelativeTo(frame);
		telaListar = frame;
	}
	
	private class Ouvinte implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnCadastrar) {
				try {
					Produto p = new Produto();
					String descricao = txtDesc.getText();
					Double preco = Double.parseDouble(txtPreco.getText());
					
					String strValidade = txtValidade.getText();
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			        Date validade = sdf.parse(strValidade);
			           
			        p.setDescricao(descricao);
			        p.setPreco(preco);
			        p.setValidade(validade);
			        
			        ProdutoDAO.cadastrar(p);
			        
			        txtDesc.setText("");
			        txtPreco.setText("");
			        txtValidade.setText("");
			        
			        telaListar.preencherTabela();
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
			setVisible(false);
			telaListar.setVisible(true);
		}
	}
}
