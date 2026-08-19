
package vista;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import javax.swing.JSeparator;
import javax.swing.JTextPane;

public class actividad extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JCheckBox chckbxPoder;
	private JCheckBox chckbxInteligencia;
	private JButton btnEnfrentar;
	private JCheckBox chckbxDao;
	private JCheckBox chckbxAlcance;

	private JButton btnArquero;
	private JButton btnGuerrero;
	private JButton btnCaballero;
	private JButton btnMago;

	private JButton btnArquero_1;
	private JButton btnGuerrero_1;
	private JButton btnCaballero_1;
	private JButton btnMago_1;

	private JSeparator separator;
	private JTextPane txtpnVs;

	int poderArquero = 60;
	int inteligenciaArquero = 60;
	int danoArquero = 75;
	int alcanceArquero = 95;

	int poderGuerrero = 85;
	int inteligenciaGuerrero = 50;
	int danoGuerrero = 90;
	int alcanceGuerrero = 40;

	int poderCaballero = 90;
	int inteligenciaCaballero = 40;
	int danoCaballero = 80;
	int alcanceCaballero = 30;

	int poderMago = 40;
	int inteligenciaMago = 95;
	int danoMago = 70;
	int alcanceMago = 90;

	String jugador1 = "";
	String jugador2 = "";

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					actividad frame = new actividad();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public actividad() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		this.contentPane.setLayout(null);

		
		this.chckbxPoder = new JCheckBox("Poder");
		this.chckbxPoder.addActionListener(this);
		this.chckbxPoder.setBounds(18, 136, 114, 25);
		this.contentPane.add(this.chckbxPoder);

		
		this.chckbxInteligencia = new JCheckBox("Inteligencia");
		this.chckbxInteligencia.addActionListener(this);
		this.chckbxInteligencia.setBounds(18, 194, 114, 25);
		this.contentPane.add(this.chckbxInteligencia);

	
		this.btnEnfrentar = new JButton("Enfrentar");
		this.btnEnfrentar.addActionListener(this);
		this.btnEnfrentar.setBounds(333, 108, 105, 27);
		this.contentPane.add(this.btnEnfrentar);

		
		this.chckbxDao = new JCheckBox("Daño");
		this.chckbxDao.addActionListener(this);
		this.chckbxDao.setBounds(18, 165, 114, 25);
		this.contentPane.add(this.chckbxDao);

		this.chckbxAlcance = new JCheckBox("Alcance");
		this.chckbxAlcance.addActionListener(this);
		this.chckbxAlcance.setBounds(18, 223, 114, 25);
		this.contentPane.add(this.chckbxAlcance);

	
		this.btnArquero = new JButton("Arquero");
		this.btnArquero.addActionListener(this);
		this.btnArquero.setBounds(12, 59, 105, 27);
		this.contentPane.add(this.btnArquero);

		this.btnGuerrero = new JButton("Guerrero");
		this.btnGuerrero.addActionListener(this);
		this.btnGuerrero.setBounds(129, 59, 105, 27);
		this.contentPane.add(this.btnGuerrero);

		this.btnCaballero = new JButton("Caballero");
		this.btnCaballero.addActionListener(this);
		this.btnCaballero.setBounds(240, 59, 99, 27);
		this.contentPane.add(this.btnCaballero);

		this.btnMago = new JButton("Mago");
		this.btnMago.addActionListener(this);
		this.btnMago.setBounds(351, 59, 76, 27);
		this.contentPane.add(this.btnMago);

		this.btnArquero_1 = new JButton("Arquero");
		this.btnArquero_1.addActionListener(this);
		this.btnArquero_1.setBounds(12, 0, 105, 27);
		this.contentPane.add(this.btnArquero_1);

		this.btnGuerrero_1 = new JButton("Guerrero");
		this.btnGuerrero_1.addActionListener(this);
		this.btnGuerrero_1.setBounds(129, 0, 105, 27);
		this.contentPane.add(this.btnGuerrero_1);

		this.btnCaballero_1 = new JButton("Caballero");
		this.btnCaballero_1.addActionListener(this);
		this.btnCaballero_1.setBounds(240, 0, 99, 27);
		this.contentPane.add(this.btnCaballero_1);

		this.btnMago_1 = new JButton("Mago");
		this.btnMago_1.addActionListener(this);
		this.btnMago_1.setBounds(351, 0, 76, 27);
		this.contentPane.add(this.btnMago_1);

		
		this.separator = new JSeparator();
		this.separator.setBounds(131, 47, 0, 0);
		this.contentPane.add(this.separator);

		this.txtpnVs = new JTextPane();
		this.txtpnVs.setBounds(156, 167, 183, 23);
		this.contentPane.add(this.txtpnVs);
	}

	public void actionPerformed(ActionEvent e) {

		
		if (e.getSource() == this.btnArquero) {
			jugador2 = "Arquero";
		}

		if (e.getSource() == this.btnGuerrero) {
			jugador2 = "Guerrero";
		}

		if (e.getSource() == this.btnCaballero) {
			jugador2 = "Caballero";
		}

		if (e.getSource() == this.btnMago) {
			jugador2 = "Mago";
		}

		if (e.getSource() == this.btnArquero_1) {
			jugador1 = "Arquero";
		}

		if (e.getSource() == this.btnGuerrero_1) {
			jugador1 = "Guerrero";
		}

		if (e.getSource() == this.btnCaballero_1) {
			jugador1 = "Caballero";
		}

		if (e.getSource() == this.btnMago_1) {
			jugador1 = "Mago";
		}

		// ENFRENTAR

		if (e.getSource() == this.btnEnfrentar) {
			enfrentar();
		}
	}

	public void enfrentar() {

		if (jugador1.equals("") || jugador2.equals("")) {
			txtpnVs.setText("Elegí los dos personajes");
			return;
		}

		int valor1 = 0;
		int valor2 = 0;

		if (chckbxPoder.isSelected()) {

			valor1 = obtenerPoder(jugador1);
			valor2 = obtenerPoder(jugador2);

		}

		if (chckbxDao.isSelected()) {

			valor1 = obtenerDano(jugador1);
			valor2 = obtenerDano(jugador2);

		}

		if (chckbxInteligencia.isSelected()) {

			valor1 = obtenerInteligencia(jugador1);
			valor2 = obtenerInteligencia(jugador2);

		}


		if (chckbxAlcance.isSelected()) {

			valor1 = obtenerAlcance(jugador1);
			valor2 = obtenerAlcance(jugador2);

		}

		if (!chckbxPoder.isSelected() &&
			!chckbxDao.isSelected() &&
			!chckbxInteligencia.isSelected() &&
			!chckbxAlcance.isSelected()) {

			txtpnVs.setText("Elegí atributo");
			return;
		}

		if (valor1 > valor2) {

			txtpnVs.setText(jugador1 + " GANA");

		} else if (valor2 > valor1) {

			txtpnVs.setText(jugador2 + " GANA");

		} else {

			txtpnVs.setText("EMPATE");
		}
	}

	public int obtenerPoder(String personaje) {

		if (personaje.equals("Arquero"))
			return poderArquero;

		if (personaje.equals("Guerrero"))
			return poderGuerrero;

		if (personaje.equals("Caballero"))
			return poderCaballero;

		if (personaje.equals("Mago"))
			return poderMago;

		return 0;
	}

	
	public int obtenerDano(String personaje) {

		if (personaje.equals("Arquero"))
			return danoArquero;

		if (personaje.equals("Guerrero"))
			return danoGuerrero;

		if (personaje.equals("Caballero"))
			return danoCaballero;

		if (personaje.equals("Mago"))
			return danoMago;

		return 0;
	}

	public int obtenerInteligencia(String personaje) {

		if (personaje.equals("Arquero"))
			return inteligenciaArquero;

		if (personaje.equals("Guerrero"))
			return inteligenciaGuerrero;

		if (personaje.equals("Caballero"))
			return inteligenciaCaballero;

		if (personaje.equals("Mago"))
			return inteligenciaMago;

		return 0;
	}

	public int obtenerAlcance(String personaje) {

		if (personaje.equals("Arquero"))
			return alcanceArquero;

		if (personaje.equals("Guerrero"))
			return alcanceGuerrero;

		if (personaje.equals("Caballero"))
			return alcanceCaballero;

		if (personaje.equals("Mago"))
			return alcanceMago;

		return 0;
	}
}

