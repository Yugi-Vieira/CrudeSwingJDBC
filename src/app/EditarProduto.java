package app;

import javax.swing.*;

import modelo.dao.ProdutoDAO;
import modelo.entidades.Produto;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;


public class EditarProduto extends JFrame {
	private static final long serialVersionUID = 1L;
	private JLabel lblDesc, lblPreco, lblValidade;
	private JTextField txtDesc, txtPreco, txtValidade;
	private JButton btnCancelar, btnSalvar;
	private Produto prod;
	
	private ListarProdutos telaListar;
	
	public EditarProduto(Produto prod){
		this.prod = prod;
		lblDesc = new JLabel("Descrição:");
		lblPreco = new JLabel("Preço:");
		lblValidade = new JLabel("Validade:");
		
		txtDesc = new JTextField(prod.getDescricao());
		txtPreco = new JTextField("" + prod.getPreco());
		txtValidade = new JTextField("" + new SimpleDateFormat("dd/MM/yyyy").format(prod.getValidade()));
		
		btnCancelar = new JButton("Cancelar");
		btnSalvar = new JButton("Salvar");
		
		JPanel pCampos = new JPanel(new GridLayout(3, 2));
		pCampos.add(lblDesc); pCampos.add(txtDesc);
		pCampos.add(lblPreco); pCampos.add(txtPreco);
		pCampos.add(lblValidade); pCampos.add(txtValidade);
		
		JPanel pBotoes = new JPanel();
		pBotoes.add(btnSalvar);
		pBotoes.add(btnCancelar);
		
		add(pCampos, BorderLayout.CENTER);
		add(pBotoes, BorderLayout.SOUTH);
		
		setTitle("Editar Produto");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setVisible(true);
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e){
				telaListar.setVisible(true);
			}
		});
		
		Ouvinte ouv = new Ouvinte();
		btnSalvar.addActionListener(ouv);
		btnCancelar.addActionListener(ouv);
	}
	
	public EditarProduto(ListarProdutos frame, Produto prod) {
		this(prod);
		setLocationRelativeTo(frame);
		this.telaListar = frame;
	}
	
	private class Ouvinte implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == btnSalvar) {
				try {
					String descricao = txtDesc.getText();
					Double preco = Double.parseDouble(txtPreco.getText());
					
					String strValidade = txtValidade.getText();
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			        Date validade = sdf.parse(strValidade);
			           
			        prod.setDescricao(descricao);
			        prod.setPreco(preco);
			        prod.setValidade(validade);
			        if (ProdutoDAO.editar(prod)) {
			        	JOptionPane.showMessageDialog(EditarProduto.this, "Produto editado com sucesso");
			        } else {
			        	JOptionPane.showMessageDialog(EditarProduto.this, "Produto não encontrado");
			        }
			        dispose();
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(EditarProduto.this, "Não foi possível editar produto");
				}
			} else {
				dispose();
			}
			telaListar.setVisible(true);
		}
	}
}
