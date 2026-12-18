package tableTalk;

import java.awt.EventQueue;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldNumOfPlayers;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainGUI frame = new MainGUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainGUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(255, 255, 240));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel labelWelcome = new JLabel("Welcome to Desi Deck");
		labelWelcome.setFont(new Font("Baskerville", Font.BOLD, 28));
		labelWelcome.setForeground(new Color(155, 11, 42));
		labelWelcome.setBounds(75, 27, 305, 32);
		contentPane.add(labelWelcome);
		
		JLabel labelSubheading = new JLabel("A game inspired by South Asian culture!");
		labelSubheading.setFont(new Font("Baskerville", Font.PLAIN, 15));
		labelSubheading.setForeground(new Color(178, 34, 34));
		labelSubheading.setBounds(97, 71, 277, 16);
		contentPane.add(labelSubheading);
		
		textFieldNumOfPlayers = new JTextField();
		textFieldNumOfPlayers.setBounds(233, 115, 130, 26);
		contentPane.add(textFieldNumOfPlayers);
		textFieldNumOfPlayers.setColumns(10);
		textFieldNumOfPlayers.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int players = getPlayers();
				validatePlayers(players);
			}
		});
		
		JButton btnWeddingEdition = new JButton("Wedding Edition");
		btnWeddingEdition.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int players = getPlayers();
				if (validatePlayers(players) == true) {
					WeddingGUI frame = new WeddingGUI(players);
					frame.setVisible(true);
				}
				
				
			}
		});
		btnWeddingEdition.setForeground(new Color(128, 0, 0));
		btnWeddingEdition.setFont(new Font("Baskerville", Font.PLAIN, 15));
		btnWeddingEdition.setBounds(143, 216, 150, 29);
		contentPane.add(btnWeddingEdition);
		
		
		JLabel labelChooseCategory = new JLabel("Choose your category:");
		labelChooseCategory.setFont(new Font("Baskerville", Font.PLAIN, 16));
		labelChooseCategory.setForeground(new Color(184, 134, 11));
		labelChooseCategory.setBounds(144, 175, 170, 29);
		contentPane.add(labelChooseCategory);
		
		JLabel labelTableTalk = new JLabel("Table Talk");
		labelTableTalk.setFont(new Font("Baskerville", Font.PLAIN, 14));
		labelTableTalk.setForeground(new Color(218, 165, 32));
		labelTableTalk.setBackground(new Color(218, 165, 32));
		labelTableTalk.setBounds(188, 6, 94, 16);
		contentPane.add(labelTableTalk);
		
		JLabel labelNumOfPlayers = new JLabel("Number of Players:");
		labelNumOfPlayers.setForeground(new Color(184, 134, 11));
		labelNumOfPlayers.setFont(new Font("Baskerville", Font.PLAIN, 18));
		labelNumOfPlayers.setBounds(44, 115, 150, 32);
		contentPane.add(labelNumOfPlayers);

	}
	public int getPlayers() {
		try {
		int number = Integer.parseInt(textFieldNumOfPlayers.getText());
		return number;
		} catch (NumberFormatException e) {
			return 0;
		}
	}
	
	public boolean validatePlayers(int players) {
		
		if (players < 1 || players > 10) {
			JOptionPane.showMessageDialog(textFieldNumOfPlayers, "Enter Number of players between 1 & 10");
			return false;
		}
		else {
			return true;
		}
		
	}
}
