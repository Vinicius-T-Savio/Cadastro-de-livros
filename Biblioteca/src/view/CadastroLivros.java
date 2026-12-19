package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;

import connection.BancoLivros;
import service.LivroService;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.awt.event.ActionEvent;
import java.awt.Component;
import javax.swing.Box;

public class CadastroLivros {

	private JFrame frmcadlivro;
	private JTextField tfCodigo;
	private JTextField tfGenero;
	private JTextField tfTitulo;
	private JTextField tfEditora;
	private JTextField tfAutor;
	private JButton btnAdd;
	private JButton btnUpt;
	private JButton btnErase;
	private JButton btnLocate;
	private JButton btnCancel;
	private JButton btnNew;
	private JButton btnOut;
	private LivroService livros;
	private BancoLivros bankL;
	private PreparedStatement ps;
	private ResultSet rs;
	private JTextField tfDataCompra;
	private static JLabel lblCodigo;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroLivros window = new CadastroLivros();
					window.frmcadlivro.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public CadastroLivros() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmcadlivro = new JFrame();
		livros = new LivroService();
		bankL = new BancoLivros();
		frmcadlivro.setForeground(new Color(0, 0, 0));
		frmcadlivro.setFont(new Font("Arial", Font.PLAIN, 20));
		frmcadlivro.setTitle("Cadastramento de livros");
		frmcadlivro.setBounds(100, 100, 645, 157);
		frmcadlivro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmcadlivro.getContentPane().setLayout(null);
		
		lblCodigo = new JLabel("Codigo:");
		lblCodigo.setFont(new Font("Arial", Font.PLAIN, 15));
		lblCodigo.setBounds(298, 10, 57, 18);
		frmcadlivro.getContentPane().add(lblCodigo);
		
		JLabel lblGenero = new JLabel("Genero:");
		lblGenero.setFont(new Font("Arial", Font.PLAIN, 15));
		lblGenero.setBounds(15, 47, 57, 18);
		frmcadlivro.getContentPane().add(lblGenero);
		
		tfCodigo = new JTextField();
		tfCodigo.setBounds(352, 11, 57, 18);
		frmcadlivro.getContentPane().add(tfCodigo);
		tfCodigo.setColumns(10);
		
		tfGenero = new JTextField();
		tfGenero.setColumns(10);
		tfGenero.setBounds(72, 48, 96, 18);
		frmcadlivro.getContentPane().add(tfGenero);
		
		tfTitulo = new JTextField();
		tfTitulo.setBounds(59, 11, 229, 18);
		frmcadlivro.getContentPane().add(tfTitulo);
		tfTitulo.setColumns(10);
		
		JLabel lblTitulo = new JLabel("Titulo:");
		lblTitulo.setFont(new Font("Arial", Font.PLAIN, 15));
		lblTitulo.setBounds(15, 12, 44, 15);
		frmcadlivro.getContentPane().add(lblTitulo);
		
		JLabel lblEditora = new JLabel("Editora:");
		lblEditora.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEditora.setBounds(178, 50, 57, 12);
		frmcadlivro.getContentPane().add(lblEditora);
		
		tfEditora = new JTextField();
		tfEditora.setBounds(232, 48, 134, 18);
		frmcadlivro.getContentPane().add(tfEditora);
		tfEditora.setColumns(10);
		
		JLabel lblDatacompra = new JLabel("Data da compra:");
		lblDatacompra.setFont(new Font("Arial", Font.PLAIN, 15));
		lblDatacompra.setBounds(376, 49, 114, 15);
		frmcadlivro.getContentPane().add(lblDatacompra);
		
		tfAutor = new JTextField();
		tfAutor.setBounds(463, 11, 139, 18);
		frmcadlivro.getContentPane().add(tfAutor);
		tfAutor.setColumns(10);
		
		if(!bankL.getCon()) {
			JOptionPane.showMessageDialog(null, "sem conexao!");
			System.exit(0);
		}
		
		btnAdd = new JButton("Adicionar");
		btnAdd.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				try {
	            	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	                LocalDate dataConvertida = LocalDate.parse(tfDataCompra.getText().trim(), formatter);
	                
				if(tfCodigo.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfCodigo.requestFocus();
					return;
				}
				if(tfTitulo.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfTitulo.requestFocus();
					return;
				}
				if(tfAutor.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfAutor.requestFocus();
					return;
				}
				if(tfAutor.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfAutor.requestFocus();
					return;
				}
				if(tfEditora.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfEditora.requestFocus();
					return;
				}
				if(tfDataCompra.getText().equals("")) {
					JOptionPane.showMessageDialog(null, "O campo código não pode estar vazio!");
					tfDataCompra.requestFocus();
					return;
				}
				livros.livro.setCodigo(Integer.parseInt(tfCodigo.getText()));
				livros.livro.setTitulo(tfTitulo.getText());
				livros.livro.setGenero(tfGenero.getText());
				livros.livro.setAutor(tfAutor.getText());
				livros.livro.setEditora(tfEditora.getText());
				livros.livro.setdataCompra(tfDataCompra.getText());
				JOptionPane.showMessageDialog(null, livros.inserirLivro());
				limparCampos();
			}catch(DateTimeParseException e1) {
					System.out.print(e1.getMessage());
				}
			}
		});
		btnAdd.setFont(new Font("Arial", Font.PLAIN, 12));
		btnAdd.setBounds(20, 86, 84, 20);
		frmcadlivro.getContentPane().add(btnAdd);
		
		btnUpt = new JButton("alterar");
		btnUpt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 try {
	            	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	                LocalDate dataConvertida = LocalDate.parse(tfDataCompra.getText().trim(), formatter);
	                }catch (DateTimeParseException e1) {
	                	JOptionPane.showMessageDialog(null, "Data inválida! Use o formato DD-MM-AAAA.");
	                }
				livros.livro.setCodigo(Integer.parseInt(tfCodigo.getText()));
				livros.livro.setTitulo(tfTitulo.getText());
				livros.livro.setGenero(tfGenero.getText());
				livros.livro.setAutor(tfAutor.getText());
				livros.livro.setEditora(tfEditora.getText());
				livros.livro.setdataCompra(tfDataCompra.getText());
				JOptionPane.showMessageDialog(null, livros.atualizarLivro());
				limparCampos();
			}
		});
		btnUpt.setFont(new Font("Arial", Font.PLAIN, 12));
		btnUpt.setBounds(114, 86, 72, 20);
		frmcadlivro.getContentPane().add(btnUpt);
		
		btnErase = new JButton("excluir");
		btnErase.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				livros.livro.setCodigo(Integer.parseInt(tfCodigo.getText()));
				livros.localizar();
				int n = JOptionPane.showConfirmDialog(null, livros.livro.getTitulo(), "Excluir o livro?", JOptionPane.YES_NO_OPTION);
				if(n == JOptionPane.YES_OPTION) {
					JOptionPane.showMessageDialog(null, livros.deletarLivro());
					limparCampos();
				}
			}
		});
		btnErase.setFont(new Font("Arial", Font.PLAIN, 12));
		btnErase.setBounds(196, 86, 72, 20);
		frmcadlivro.getContentPane().add(btnErase);
		
		btnLocate = new JButton("localizar");
		btnLocate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				atualizarCampos();
			}
		});
		btnLocate.setFont(new Font("Arial", Font.PLAIN, 12));
		btnLocate.setBounds(278, 86, 82, 20);
		frmcadlivro.getContentPane().add(btnLocate);
		
		btnCancel = new JButton("Cancelar");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnCancel.setFont(new Font("Arial", Font.PLAIN, 12));
		btnCancel.setBounds(370, 86, 84, 20);
		frmcadlivro.getContentPane().add(btnCancel);
		
		btnOut = new JButton("sair");
		btnOut.setFont(new Font("Arial", Font.PLAIN, 12));
		btnOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					bankL.con.close();
				} catch (SQLException e5) {
					// TODO Auto-generated catch block
					System.out.print(e5.getMessage());
				}
				System.exit(0);
			}
		});
		btnOut.setBounds(557, 86, 57, 20);
		frmcadlivro.getContentPane().add(btnOut);
		
		JLabel lblAutor = new JLabel("Autor:");
		lblAutor.setFont(new Font("Arial", Font.PLAIN, 15));
		lblAutor.setBounds(419, 13, 44, 12);
		frmcadlivro.getContentPane().add(lblAutor);
		
		tfDataCompra = new JTextField();
		tfDataCompra.setFont(new Font("Tahoma", Font.PLAIN, 15));
		tfDataCompra.setBounds(492, 48, 84, 18);
		frmcadlivro.getContentPane().add(tfDataCompra);
		tfDataCompra.setColumns(10);
		
		btnNew = new JButton("Novo");
		btnNew.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
				setBotoes(false, false, true, true, true, true);
			}
		});
		btnNew.setBounds(463, 86, 84, 20);
		frmcadlivro.getContentPane().add(btnNew);
		frmcadlivro.setResizable(false);
		
	}
	public void limparCampos() {
		tfCodigo.setText("");
		tfTitulo.setText("");
		tfGenero.setText("");
		tfAutor.setText("");
		tfEditora.setText("");
		tfDataCompra.setText("");
		tfCodigo.requestFocus();
		setBotoes(true, true, false, false, false, false);
	}
	public void atualizarCampos() {
		livros.livro.setCodigo(Integer.parseInt(tfCodigo.getText()));
		if(livros.localizar()) {
			tfCodigo.setText(String.valueOf(livros.livro.getCodigo()));
			tfTitulo.setText(livros.livro.getTitulo());
			tfGenero.setText(livros.livro.getGenero());
			tfAutor.setText(livros.livro.getAutor());
			tfEditora.setText(livros.livro.getEditora());
			tfDataCompra.setText(livros.livro.getdataCompra());
			JOptionPane.showMessageDialog(null, "livro encontrado!");
			setBotoes(true, true, false, true, true, true);
		}else {
			JOptionPane.showMessageDialog(null, "Livro não encontrado");
			limparCampos();
		}
	}
	public void setBotoes(boolean bNovo, boolean bLocalizar, boolean bGravar, boolean bAlterar, boolean bExcluir, boolean bCancelar) {
		btnNew.setEnabled(bNovo);
		btnLocate.setEnabled(bLocalizar);
		btnAdd.setEnabled(bGravar);
		btnUpt.setEnabled(bAlterar);
		btnErase.setEnabled(bExcluir);
		btnCancel.setEnabled(bCancelar);
	}
}
