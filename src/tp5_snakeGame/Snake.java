package tp5_snakeGame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Snake extends JFrame {
	
	Color couleurTete , couleurCorp ,couleurObstacle, couleurZone , couleurRepas ;
	int nbCelluleX, nbCelluleY, largeurCellule, marge;
	Direction direction;
	Cellule repas;
	ArrayList<Cellule> obstacles ;
	ArrayList<Cellule> serpant;
	ArrayList<Cellule> next;
	
	int vitesse;
	
	Timer horloge;
	
	JPanel notrePanel;

	void initialiserJeu() {
		
		couleurTete = Color.red;
		couleurCorp = Color.green;
		couleurObstacle = Color.blue;
		couleurZone = Color.black;
		couleurRepas = Color.yellow;
		
		direction = Direction.droit;
		
		vitesse=300;
		
		nbCelluleX=50;
		nbCelluleY=30;
		largeurCellule=20;
		marge=50;
		
		serpant = new ArrayList<Cellule>();
		serpant.add(new Cellule(25,nbCelluleY/2,couleurTete));
		serpant.add(new Cellule(24,nbCelluleY/2,couleurCorp));
		serpant.add(new Cellule(23,nbCelluleY/2,couleurCorp));
		serpant.add(new Cellule(22,nbCelluleY/2,couleurCorp));
		serpant.add(new Cellule(21,nbCelluleY/2,couleurCorp));

		obstacles = new ArrayList<Cellule>();
		for (int i = nbCelluleX/4 ; i<=nbCelluleX*3/4 ; i++) {
			
			obstacles.add(new Cellule(i,nbCelluleY/3,couleurObstacle));
			obstacles.add(new Cellule(i,nbCelluleY*2/3,couleurObstacle));
			
		}
		
		repas=genererRepas();	
		
	}

	Cellule genererRepas() {
	    Random rand = new Random();
	    boolean flag;
	    int x, y;
	    do {
	        flag = false;   // on suppose la position valide
	        x = rand.nextInt(nbCelluleX);
	        y = rand.nextInt(nbCelluleY);

	        for (Cellule c : serpant) {
	            if (x == c.x && y == c.y) {
	                flag = true;   // position invalide
	                break;
	            }
	        }

	        if (!flag) {   // inutile de tester les obstacles si déjà invalide
	            for (Cellule c : obstacles) {
	                if (x == c.x && y == c.y) {
	                    flag = true;
	                    break;
	                }
	            }
	        }
	    } while (flag);   // on recommence tant que la position est invalide
	    return new Cellule(x, y, couleurRepas);
	}
	
	public Snake() {
		initialiserJeu();
		this.setTitle("Jeu Snake!");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(nbCelluleX*largeurCellule + marge*2 + 7*2 , nbCelluleY*largeurCellule + marge*2 + 7*2 );
		this.setLocationRelativeTo(null);
		this.setVisible(true);
		
		notrePanel = new JPanel() {
			@Override
			public void paint(Graphics g) {
				super.paint(g);
				
				g.setColor(couleurZone);
				g.fillRect(marge, marge, nbCelluleX*largeurCellule, nbCelluleY*largeurCellule);
				
				
				for(Cellule s : serpant) {
					dessinerCellule(s, g);
				}
				
				for(Cellule o : obstacles) {
					dessinerCellule(o, g);
				}
				
				dessinerCellule(repas, g);
				
			}
		};
		this.setContentPane(notrePanel);
		
		horloge = new Timer(vitesse, new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				move();
				repaint();
			}
		});
		horloge.start();
		
		this.setVisible(true);

		this.addKeyListener(new KeyAdapter() {
			
			@Override
			public void keyPressed(KeyEvent e) {
				super.keyPressed(e);
				if(e.getKeyCode()== KeyEvent.VK_LEFT && direction!=Direction.droit) 
					direction=Direction.gauche;
				if(e.getKeyCode()== KeyEvent.VK_RIGHT && direction!=Direction.gauche) 
					direction=Direction.droit;
				if(e.getKeyCode()== KeyEvent.VK_UP && direction!=Direction.bas) 
					direction=Direction.haut;
				if(e.getKeyCode()== KeyEvent.VK_DOWN && direction!=Direction.haut) 
					direction=Direction.bas;
					
					
				
			}
		});		
	}
	
	void dessinerCellule(Cellule c , Graphics g ) {
		g.setColor(c.couleur);
		g.fillRect(c.x*largeurCellule+marge, c.y*largeurCellule+marge, largeurCellule, largeurCellule);

	}
	
	void move() {
		
		ArrayList<Cellule> next = new ArrayList<>();
		
		
		serpant.get(serpant.size()-1).x=serpant.get(0).x;
		serpant.get(serpant.size()-1).y=serpant.get(0).y;
		
		next.add(serpant.get(0));
		next.add(serpant.get(serpant.size()-1));
		next.addAll(serpant.subList(1,	serpant.size()-1));
		
		serpant=next;

	
		if (direction==Direction.gauche)
			serpant.get(0).x--;
		if (direction==Direction.droit)
			serpant.get(0).x++;
		if (direction==Direction.haut)
			serpant.get(0).y--;
		if (direction==Direction.bas)
			serpant.get(0).y++;
		
		
		if (serpant.get(0).x==nbCelluleX)
			serpant.get(0).x=0;
		if (serpant.get(0).x==-1)
			serpant.get(0).x=nbCelluleX-1;
		if (serpant.get(0).y==nbCelluleY)
			serpant.get(0).y=0;
		if (serpant.get(0).y==-1)
			serpant.get(0).y=nbCelluleY-1;
		
		if(serpant.get(0).x==repas.x&&serpant.get(0).y==repas.y)
		{
			Cellule c=new Cellule(serpant.get(serpant.size()-1).x,serpant.get(serpant.size()-1).y , couleurCorp);
			serpant.add(c);
			repas=genererRepas();
		}
		
		for (Cellule c :obstacles) {
			if(serpant.get(0).x==c.x && serpant.get(0).y==c.y)
			{
				horloge.stop();
				System.out.println("Game Over");
			}
			
		}
	}
	
	public static void main(String[] args) {
		new Snake();
		
	}

}
