package es.studium.tiendecita;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Articulos extends JFrame{
	public Articulos() {
		setTitle("Articulos");
		getContentPane().setLayout(null);
		
		JButton btnAlta = new JButton("Alta");
		btnAlta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
	            new AltaArticulos().setVisible(true);
			}
		});
		btnAlta.setBounds(66, 35, 149, 53);
		getContentPane().add(btnAlta);
		
		
		JButton btnBaja = new JButton("Baja");
		btnBaja.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
	            new BajaArticulos().setVisible(true);
			}
		});
		btnBaja.setBounds(225, 35, 140, 53);
		getContentPane().add(btnBaja);
		
		JButton btnModificacion = new JButton("Modificación");
		btnModificacion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
	            new ModificacionArticulos().setVisible(true);
			}
		});
		btnModificacion.setBounds(66, 99, 149, 53);
		getContentPane().add(btnModificacion);
		
		JButton btnConsulta = new JButton("Consulta");
		btnConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
	            new ConsultaArticulos().setVisible(true);
			}
		});
		btnConsulta.setBounds(225, 99, 140, 53);
		getContentPane().add(btnConsulta);
		
		JButton btnAtras = new JButton("Atrás");
		btnAtras.setBounds(175, 195, 89, 23);
		getContentPane().add(btnAtras);
		
	    btnAtras.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            setVisible(false);
	            new MenuPrincipal().setVisible(true);

	        }
	    });
	    
	    setSize(450,268);
	    setLocationRelativeTo(null);
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setVisible(true);

	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
