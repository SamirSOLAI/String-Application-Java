package samirSOLAI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ApplicationString {

	private JFrame frame;
	String s;
	int i;
	int j;
	private JTextField intialString;
	private JTextField iField;
	private JTextField jField;
	private JTextField substringTextij;
	private JTextField charAtText;
	private JTextField subStringtextI;
	private JLabel a;
	private JLabel b;
	private JLabel charlabel;
	private JLabel substringijlabel;
	private JLabel susbtringlabel;
	
	
	
	public int addI() {
		if (i<s.length()) { 
		return this.i++;
		} 
		return i;
	}
	
	public int minusI() {
		if (i>0) {
			return this.i--;
			
		}
		return i;
	}
	
	public int addJ() {
		if (j<s.length()) { 
			return this.j++;
			} 
			return j;	}
	
	
	public int minusJ() {
		if (j>0) {
			return this.j--;
			
		}
		return j;
	}
	
	
	
	public void updateUI () {
		
		iField.setText(String.valueOf(this.i));
		jField.setText(String.valueOf(this.j));
		
		charAtText.setText(""  + this.s.charAt(i));
		subStringtextI.setText(s.substring(i));
		substringTextij.setText(s.substring(i,j));
		


		
	
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ApplicationString window = new ApplicationString();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ApplicationString() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(new GridLayout(3, 0, 0, 0));
		
		JPanel upperPanel = new JPanel();
		frame.getContentPane().add(upperPanel);
		
		JLabel lblNewLabel = new JLabel("String s = ");
		upperPanel.add(lblNewLabel);
		
		intialString = new JTextField();
		intialString.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 s = intialString.getText();
				updateUI();
			}
		});
	
		
		upperPanel.add(intialString);
		intialString.setColumns(10);
		
		JPanel midPanel = new JPanel();
		frame.getContentPane().add(midPanel);
		
		a = new JLabel("int i =");
		midPanel.add(a);
		
		JPanel panel_2 = new JPanel();
		midPanel.add(panel_2);
		panel_2.setLayout(new GridLayout(3, 0, 0, 0));
		
		JButton btnNewButton = new JButton("▲");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addI();
				updateUI();

			}
		});
		panel_2.add(btnNewButton);
		
		iField = new JTextField();
		panel_2.add(iField);
		iField.setColumns(10);
		
		JButton down = new JButton("▼");
		down.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				minusI();
				updateUI();
			}
		});
		panel_2.add(down);
		
		b = new JLabel("int j =");
		midPanel.add(b);
		
		JPanel panel_2_1 = new JPanel();
		midPanel.add(panel_2_1);
		panel_2_1.setLayout(new GridLayout(3, 0, 0, 0));
		
		JButton upJButton = new JButton("▲");
		upJButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addJ();
				updateUI();
			}
		});
		panel_2_1.add(upJButton);
		
		jField = new JTextField();
		jField.setColumns(10);
		panel_2_1.add(jField);
		
		JButton downJButton = new JButton("▼");
		downJButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				minusJ();
				updateUI();

			}
		});
		panel_2_1.add(downJButton);
		
		JPanel lastPanel = new JPanel();
		frame.getContentPane().add(lastPanel);
		lastPanel.setLayout(new GridLayout(4, 0, 0, 0));
		
		JLabel lblNewLabel_2 = new JLabel("Résultats : ");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.LEFT);
		lastPanel.add(lblNewLabel_2);
		
		JPanel panel_1 = new JPanel();
		lastPanel.add(panel_1);
		
		charlabel = new JLabel("S.charAt(i) vaut : ");
		panel_1.add(charlabel);
		
		charAtText = new JTextField();
		charAtText.setColumns(10);
		panel_1.add(charAtText);
		
		JPanel panel_3 = new JPanel();
		lastPanel.add(panel_3);
		
		susbtringlabel = new JLabel("S.subString(i) vaut : ");
		panel_3.add(susbtringlabel);
		
		subStringtextI = new JTextField();
		subStringtextI.setColumns(10);
		panel_3.add(subStringtextI);
		
		JPanel panel = new JPanel();
		lastPanel.add(panel);
		
		substringijlabel = new JLabel("S.Substring(i,j) vaut : ");
		panel.add(substringijlabel);
		
		substringTextij = new JTextField();
		panel.add(substringTextij);
		substringTextij.setColumns(10);
		
		
		
		//// initialization de l'interface
		
		this.s="hello world";
		this.i=1;
		this.j=2;
		
		
		//Initialiser le string de base
		intialString.setText(s);
		
		//methode (définit en haut) qui update toutes les cases de l'interface
		updateUI();   
		
		//interdire à l'utilisateur de modifier les cases de "Resultat"
		charAtText.setEditable(false);
		subStringtextI.setEditable(false);
		substringTextij.setEditable(false);
		
		
	
		
		
		

		
	
		
		
		
		
		////

	}
	

}
