package tableTalk;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class WeddingGUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int totalPlayers;
	private int currentPlayer = 1;
	private JLabel labelPlayerNum;
	private JLabel labelQuestion;
	private DesiDeckWeddingEdition Wedding;
	private JLabel labelTableTalk;


	/**
	 * Create the frame.
	 */
	public WeddingGUI(int players) {
		this.totalPlayers = players;
		Wedding = new DesiDeckWeddingEdition();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Wedding Edition");
		lblNewLabel.setForeground(new Color(165, 42, 42));
		lblNewLabel.setFont(new Font("Baskerville", Font.BOLD, 28));
		lblNewLabel.setBounds(103, 27, 255, 33);
		contentPane.add(lblNewLabel);
		
		labelPlayerNum = new JLabel("");
		labelPlayerNum.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		labelPlayerNum.setForeground(new Color(184, 134, 11));
		labelPlayerNum.setBounds(6, 81, 170, 33);
		contentPane.add(labelPlayerNum);
		labelPlayerNum.setText("Player " + currentPlayer + " turn");
		
		JButton btnNext = new JButton("Next");
		btnNext.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerTurn();
			}
		});
		btnNext.setFont(new Font("Baskerville", Font.PLAIN, 16));
		btnNext.setForeground(new Color(184, 134, 11));
		btnNext.setBounds(309, 221, 117, 29);
		contentPane.add(btnNext);
		
		labelQuestion = new JLabel("");
		labelQuestion.setForeground(new Color(178, 34, 34));
		labelQuestion.setBounds(6, 98, 438, 69);
		contentPane.add(labelQuestion);
		labelQuestion.setText(Wedding.MostLikelyTo());
		
		JButton btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnExit.setForeground(new Color(184, 134, 11));
		btnExit.setFont(new Font("Baskerville", Font.PLAIN, 16));
		btnExit.setBounds(309, 180, 117, 29);
		contentPane.add(btnExit);
		
		labelTableTalk = new JLabel("Table Talk");
		labelTableTalk.setForeground(new Color(184, 134, 11));
		labelTableTalk.setFont(new Font("Baskerville", Font.PLAIN, 14));
		labelTableTalk.setBounds(176, 6, 95, 16);
		contentPane.add(labelTableTalk);

	}
	
	public void playerTurn() {
		currentPlayer++;
		if (currentPlayer > totalPlayers) {
			JOptionPane.showMessageDialog(contentPane, "Round is now over");
			dispose();
		}
		else {
			labelPlayerNum.setText("Player " + currentPlayer + " turn");
			labelQuestion.setText(Wedding.MostLikelyTo());
		}
	}

}
