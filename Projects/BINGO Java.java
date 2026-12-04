
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import javax.swing.JLabel;


public class Bingo_Frame extends javax.swing.JFrame {
        private Random rand = new Random();
        private String currentPattern;
        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Bingo_Frame.class.getName());
        private List<Integer> drawnNumbers = new ArrayList<>();
        private List<Integer> allNumbers = new ArrayList<>();
        private JPanel drawnPanel;
        private Timer autoDrawTimer;
        private boolean gameOver=false;
        private Set<Integer> drawnSet= new HashSet<>();
        private int player1Score = 0;
        private int player2Score = 0;
    
    public Bingo_Frame() {
        initComponents();
        setupBoardListeners();
        
            drawnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            drawnPanel.setBackground (new java.awt.Color(235, 230, 248));
        
            jPanel3.setLayout(new BorderLayout());
            jPanel3.add(jLabel1, BorderLayout.NORTH);
            jPanel3.add(drawnPanel, BorderLayout.CENTER);
        
                //para marked na agad
                Free1.setSelected(true);
                Free1.setBackground(new java.awt.Color(240,132,189));
                FREE2.setSelected(true);
                FREE2.setBackground(new java.awt.Color(177,89,195));
        
                    assignNumbers();
                    Player1.setText("Player 1: " + player1Score);
                    Player2.setText("Player 2: " + player2Score);
                    setupDrawPool();
                    setRandomPattern();  //Magdisplay what pattern need
                        
                        //Pagdraw ng mga numbers every 3 secs
                        autoDrawTimer = new Timer(3000, e -> {
                            if (!allNumbers.isEmpty()){
                                int drawn = allNumbers.remove(0);
                                drawnNumbers.add(0,drawn);
                                drawnSet.add(drawn);
                                showDrawnNumber(drawn);
                 
                            if(drawnNumbers.size()>13){
                                drawnNumbers = drawnNumbers.subList(0,13);
                            }
                            
                                    Shuffling.setText(" ");
                                    animateDrawnNumbers();
                
                                        Timer botDelay = new Timer (500, ev ->{
                                            botPlayer(drawn);
                                            ((Timer)ev.getSource()).setRepeats(false);
                                            ((Timer)ev.getSource()).stop();
                                        });
                                        
                                        botDelay.setRepeats(false);
                                        botDelay.start();
                            }
                            });
    
                                        autoDrawTimer.start();
    }
    
    //for numbers
    private void assignNumbers() {
        // Player 1
        List<Integer> b1 = getUniqueNumbers(1, 5);
        List<Integer> i1 = getUniqueNumbers(16, 5);
        List<Integer> n1 = getUniqueNumbers(31, 4);
        List<Integer> g1 = getUniqueNumbers(46, 5);
        List<Integer> o1 = getUniqueNumbers(61, 5);

        p1b1.setText(String.valueOf(b1.get(0))); 
        p1b2.setText(String.valueOf(b1.get(1)));
        p1b3.setText(String.valueOf(b1.get(2))); 
        p1b4.setText(String.valueOf(b1.get(3)));
        p1b5.setText(String.valueOf(b1.get(4)));

        p1i1.setText(String.valueOf(i1.get(0))); 
        p1i2.setText(String.valueOf(i1.get(1)));
        p1i3.setText(String.valueOf(i1.get(2))); 
        p1i4.setText(String.valueOf(i1.get(3)));
        p1i5.setText(String.valueOf(i1.get(4)));

        p1n1.setText(String.valueOf(n1.get(0))); 
        p1n2.setText(String.valueOf(n1.get(1)));
        p1n4.setText(String.valueOf(n1.get(2))); 
        p1n5.setText(String.valueOf(n1.get(3)));

        p1g1.setText(String.valueOf(g1.get(0))); 
        p1g2.setText(String.valueOf(g1.get(1)));
        p1g3.setText(String.valueOf(g1.get(2))); 
        p1g4.setText(String.valueOf(g1.get(3)));
        p1g5.setText(String.valueOf(g1.get(4)));

        p1o1.setText(String.valueOf(o1.get(0))); 
        p1o2.setText(String.valueOf(o1.get(1)));
        p1o3.setText(String.valueOf(o1.get(2))); 
        p1o4.setText(String.valueOf(o1.get(3)));
        p1o5.setText(String.valueOf(o1.get(4)));

        // Player 2
        List<Integer> b2 = getUniqueNumbers(1, 5);
        List<Integer> i2 = getUniqueNumbers(16, 5);
        List<Integer> n2 = getUniqueNumbers(31, 4);
        List<Integer> g2 = getUniqueNumbers(46, 5);
        List<Integer> o2 = getUniqueNumbers(61, 5);

        p2b1.setText(String.valueOf(b2.get(0))); 
        p2b2.setText(String.valueOf(b2.get(1)));
        p2b3.setText(String.valueOf(b2.get(2))); 
        p2b4.setText(String.valueOf(b2.get(3)));
        p2b5.setText(String.valueOf(b2.get(4)));

        p2i1.setText(String.valueOf(i2.get(0))); 
        p2i2.setText(String.valueOf(i2.get(1)));
        p2i3.setText(String.valueOf(i2.get(2))); 
        p2i4.setText(String.valueOf(i2.get(3)));
        p2i5.setText(String.valueOf(i2.get(4)));

        p2n1.setText(String.valueOf(n2.get(0))); 
        p2n2.setText(String.valueOf(n2.get(1)));
        p2n4.setText(String.valueOf(n2.get(2))); 
        p2n5.setText(String.valueOf(n2.get(3)));

        p2g1.setText(String.valueOf(g2.get(0))); 
        p2g2.setText(String.valueOf(g2.get(1)));
        p2g3.setText(String.valueOf(g2.get(2))); 
        p2g4.setText(String.valueOf(g2.get(3)));
        p2g5.setText(String.valueOf(g2.get(4)));

        p2o1.setText(String.valueOf(o2.get(0))); 
        p2o2.setText(String.valueOf(o2.get(1)));
        p2o3.setText(String.valueOf(o2.get(2))); 
        p2o4.setText(String.valueOf(o2.get(3)));
        p2o5.setText(String.valueOf(o2.get(4)));
    }
    
    //para sa pagslide ng mga numbers every time may bago
    private void animateDrawnNumbers(){
        Shuffling.setLocation(505, Shuffling.getY());
        
        Timer timer = new Timer(10, null);
        timer.addActionListener(ev ->{
            int x = Shuffling.getX();
            if(x>876){
                Shuffling.setLocation(x-5, Shuffling.getY());
            }
            else {
                ((Timer) ev.getSource()).stop();
            }
        });
                timer.start();
    }
    
    //para hindi mauulit ung numbers sa isang column
    private List<Integer> getUniqueNumbers(int min, int count){
        List<Integer> numbers = new ArrayList<>();
        while (numbers.size() <count){
            int num = rand.nextInt(15) + min;
                if (!numbers.contains(num)){
                    numbers.add(num);
                }
        }
        return numbers;
    }
    
    //pagrandomize ng patterns
    private void setRandomPattern(){
        String[] patterns = {"Straight Line (Vertical)",
            "Straight Line (Horizontal)",
            "Straight Line (Diagonal)",
            "Four Corners", "X Pattern", "Full Block"};
                int choice = rand.nextInt(patterns.length);
                currentPattern = patterns[choice];
    
                //Show sa JOptionPane
                JOptionPane.showMessageDialog(this, "Pattern to win this round: " +currentPattern);
      
                //Magshow lagi pattern
                PatternLabel.setText("Current Pattern: " +currentPattern);
    }

    //PATTERN CHECKING
    private boolean checkPattern(JToggleButton[] buttons){
        for(JToggleButton btn : buttons){
            if (!btn.isSelected()){
                return false;
            }
        }
        return true;
    }
    
    // para kapag may nanalo di na makakapindot uli
    private void endGame(String winner){
        if(gameOver) return;
         gameOver = true;
         autoDrawTimer.stop();
         
         //para sa scores
            if(winner.contains("Player 1")){
                player1Score++;
            } else {
                player2Score++;
            }
            
        //para mag update ung scores
        Player1.setText("Player 1: " + player1Score);
        Player2.setText("Player 2: " + player2Score);
            
        // show winner message
        JLabel label = new JLabel("o(( >.<))o " +winner+ " o((>.< ))o",JLabel.CENTER);
        label.setFont(new Font("Copperplate Gothic Bold",Font.PLAIN,24));
        label.setForeground(new java.awt.Color(15, 82, 186));
        JOptionPane.showMessageDialog(this, label, "BINGO Winner", JOptionPane.PLAIN_MESSAGE);
        
        //disable buttons
        JToggleButton[] allP1={
            p1b1, p1b2, p1b3, p1b4, p1b5,
            p1i1, p1i2, p1i3, p1i4, p1i5,
            p1n1, p1n2, Free1, p1n4, p1n5,
            p1g1, p1g2, p1g3, p1g4, p1g5,
            p1o1, p1o2, p1o3, p1o4, p1o5
        };
        JToggleButton[] allP2={
            p2b1, p2b2, p2b3, p2b4, p2b5,
            p2i1, p2i2, p2i3, p2i4, p2i5,
            p2n1, p2n2, FREE2, p2n4, p2n5,
            p2g1, p2g2, p2g3, p2g4, p2g5,
            p2o1, p2o2, p2o3, p2o4, p2o5
        };
        
        for(JToggleButton btn : allP1) btn.setEnabled(false);
        for(JToggleButton btn : allP2) btn.setEnabled(false);
        
        //para mag ask if magretry
        int choice = JOptionPane.showConfirmDialog(this, "Play Again?","Game Over", JOptionPane.YES_NO_OPTION);
        if(choice == JOptionPane.YES_OPTION){
            resetGame();
        }
        else{
            System.exit(0); //para magclose game
        }
    }
    
    //Reset Game
    private void resetGame(){
         assignNumbers();//reassign ng numbers (player 1)
        setupDrawPool();
        setRandomPattern();//pick new pattern
        
        //clear numbers
        drawnPanel.removeAll();
        drawnPanel.revalidate();
        drawnPanel.repaint();
        
        //restart autoDraw
        autoDrawTimer.stop();
        autoDrawTimer.start();
        gameOver = false;
        
        clearBoardListeners();
        setupBoardListeners();
         
    }
    
    private void resetButtonColors(){
        //reset p1 buttons
        JToggleButton[] p1b = {p1b1,p1b2,p1b3,p1b4,p1b5};
        JToggleButton[] p1i = {p1i1,p1i2,p1i3,p1i4,p1i5};
        JToggleButton[] p1n = {p1n1,p1n2,p1n4,p1n5};
        JToggleButton[] p1g = {p1g1,p1g2,p1g3,p1g4,p1g5};
        JToggleButton[] p1o = {p1o1,p1o2,p1o3,p1o4,p1o5};
        
            for (JToggleButton btn:p1b){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(207,236,243));
                btn.setEnabled(true);}
            for (JToggleButton btn:p1i){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(249,178,215));
                btn.setEnabled(true);}
            for (JToggleButton btn:p1n){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(218,249,222));
                btn.setEnabled(true);}
            for (JToggleButton btn:p1g){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(246,255,220));
                btn.setEnabled(true);}
            for (JToggleButton btn:p1o){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(235,214,251));
                btn.setEnabled(true);}
        
                    //reset P2 buttons
                    JToggleButton[] p2b = {p2b1,p2b2,p2b3,p2b4,p2b5};
                    JToggleButton[] p2i = {p2i1,p2i2,p2i3,p2i4,p2i5};
                    JToggleButton[] p2n = {p2n1,p2n2,p2n4,p2n5};
                    JToggleButton[] p2g = {p2g1,p2g2,p2g3,p2g4,p2g5};
                    JToggleButton[] p2o = {p2o1,p2o2,p2o3,p2o4,p2o5};
        
            for (JToggleButton btn:p2b){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(207,236,243));
                btn.setEnabled(true);}
            for (JToggleButton btn:p2i){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(249,178,215));
                btn.setEnabled(true);}
            for (JToggleButton btn:p2n){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(218,249,222));
                btn.setEnabled(true);}
            for (JToggleButton btn:p2g){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(246,255,220));
                btn.setEnabled(true);}
            for (JToggleButton btn:p2o){
                btn.setSelected(false);
                btn.setBackground(new java.awt.Color(235,214,251));
                btn.setEnabled(true);}
            Free1.setSelected(true);
            Free1.setBackground(new java.awt.Color(240,132,189));
            Free1.setEnabled(true);
        
            FREE2.setSelected(true);
            FREE2.setBackground(new java.awt.Color(177,89,195));
            FREE2.setEnabled(true);
        }
    
    private void setupBoardListeners(){
        enableDrawnNumbers();
    }
    
    private void clearBoardListeners(){
        JToggleButton[] allButtons ={
            p1b1, p1b2, p1b3, p1b4, p1b5,
            p1i1, p1i2, p1i3, p1i4, p1i5,
            p1n1, p1n2, Free1, p1n4, p1n5,
            p1g1, p1g2, p1g3, p1g4, p1g5,
            p1o1, p1o2, p1o3, p1o4, p1o5,
            p2b1, p2b2, p2b3, p2b4, p2b5,
            p2i1, p2i2, p2i3, p2i4, p2i5,
            p2n1, p2n2, FREE2, p2n4, p2n5,
            p2g1, p2g2, p2g3, p2g4, p2g5,
            p2o1, p2o2, p2o3, p2o4, p2o5
        };
        
        for(JToggleButton btn : allButtons){
            for (java.awt.event.ActionListener al: btn.getActionListeners()){
                btn.removeActionListener(al);
            }
        }
    }
    
    private void setupDrawPool(){
        allNumbers.clear();
        drawnNumbers.clear();
        drawnSet.clear();
        for(int i = 1; i <= 75; i++){
        allNumbers.add(i);
    }
        Collections.shuffle(allNumbers);
    }
    
    //Patterns
    private void checkAllPatternPlayer1(){
        switch(currentPattern){
           //straight line
            case "Straight Line (Vertical)":
    //column
    JToggleButton[] column1 = {p1b1, p1b2, p1b3, p1b4, p1b5};
    JToggleButton[] column2 = {p1i1, p1i2, p1i3, p1i4, p1i5};
    JToggleButton[] column3 = {p1n1, p1n2, Free1, p1n4, p1n5};
    JToggleButton[] column4 = {p1g1, p1g2, p1g3, p1g4, p1g5};
    JToggleButton[] column5 = {p1o1, p1o2, p1o3, p1o4, p1o5};
    if (checkPattern(column1)||checkPattern(column2)||checkPattern(column3)||checkPattern(column4)||checkPattern(column5)){
       endGame("Player 1 BINGO! Straight Line (Vertical)");
   } break;
    
    case "Straight Line (Horizontal)":
                //rows
    JToggleButton[] row1 = {p1b1, p1i1, p1n1, p1g1, p1o1};
    JToggleButton[] row2 = {p1b2, p1i2, p1n2, p1g2, p1o2};
    JToggleButton[] row3 = {p1b3, p1i3, Free1, p1g3, p1o3};
    JToggleButton[] row4 = {p1b4, p1i4, p1n4, p1g4, p1o4};
    JToggleButton[] row5 = {p1b5, p1i5, p1n5, p1g5, p1o5};
    if (checkPattern(row1)||checkPattern(row2)||checkPattern(row3)||checkPattern(row4)||checkPattern(row5)){
     endGame("Player 1 BINGO! Straight Line (Horizontal)");   
    }
    break;
    
    case "Straight Line (Diagonal)":
    //diagonal
    JToggleButton[] diagonal1 = {p1b1, p1i2,Free1, p1g4, p1o5};
    JToggleButton[] diagonal2 = {p1b5, p1i4,Free1, p1g2, p1o1};
    if (checkPattern(diagonal1)||checkPattern(diagonal2)){
        endGame("Player 1 BINGO! Straight Line (Diagonal)");
    }
   break;
   
    case "Four Corners":
   //Four Corners
   JToggleButton[] corners = {p1b1, p1b5, p1o1, p1o5};
   if(checkPattern(corners)){
          endGame("Player 1 BINGO! Four Corners");}
   break;
   
            case "X Pattern":
   //X Pattern
   JToggleButton[] diagonal01 = {p1b1, p1i2,Free1, p1g4, p1o5};
   JToggleButton[] diagonal02 = {p1b5, p1i4,Free1, p1g2, p1o1};
   if (checkPattern(diagonal01)&& checkPattern(diagonal02)){
        endGame("Player 1 BINGO! X Pattern"); 
   }
   break;
   
    case "Full Block":
   //Full Block
   JToggleButton[]allButtons = {
       p1b1, p1b2, p1b3, p1b4, p1b5,
       p1i1, p1i2, p1i3, p1i4, p1i5,
       p1n1, p1n2, Free1, p1n4, p1n5,
       p1g1, p1g2, p1g3, p1g4, p1g5,
       p1o1, p1o2, p1o3, p1o4, p1o5};
   
   if (checkPattern(allButtons)){
        endGame("Player 1 BINGO! Full Block");
   }
   break;
    }
    }
    
    private void checkAllPatternPlayer2(){
        switch(currentPattern){
           //straight line
            case "Straight Line (Vertical)":
    //column
    JToggleButton[] column1 = {p2b1, p2b2, p2b3, p2b4, p2b5};
    JToggleButton[] column2 = {p2i1, p2i2, p2i3, p2i4, p2i5};
    JToggleButton[] column3 = {p2n1, p2n2, FREE2, p2n4, p2n5};
    JToggleButton[] column4 = {p2g1, p2g2, p2g3, p2g4, p2g5};
    JToggleButton[] column5 = {p2o1, p2o2, p2o3, p2o4, p2o5};
    if (checkPattern(column1)||checkPattern(column2)||checkPattern(column3)||checkPattern(column4)||checkPattern(column5)){
    endGame("Player 2 BINGO! Straight Line (Vertical)");  
    } break;
    
    case "Straight Line (Horizontal)":
                //rows
    JToggleButton[] row1 = {p2b1, p2i1, p2n1, p2g1, p2o1};
    JToggleButton[] row2 = {p2b2, p2i2, p2n2, p2g2, p2o2};
    JToggleButton[] row3 = {p2b3, p2i3, FREE2, p2g3, p2o3};
    JToggleButton[] row4 = {p2b4, p2i4, p2n4, p2g4, p2o4};
    JToggleButton[] row5 = {p2b5, p2i5, p2n5, p2g5, p2o5};
    if (checkPattern(row1)||checkPattern(row2)||checkPattern(row3)||checkPattern(row4)||checkPattern(row5)){
       endGame("Player 2 BINGO! Straight Line (Horizontal)");
    }break;
    
    case "Straight Line (Diagonal)":
    //diagonal
    JToggleButton[] diagonal1 = {p2b1, p2i2,FREE2, p2g4, p2o5};
    JToggleButton[] diagonal2 = {p2b5, p2i4,FREE2, p2g2, p2o1};
    if (checkPattern(diagonal1)||checkPattern(diagonal2)){
     endGame("Player 2 BINGO! Straight Line (Diagonal)");
    } break;
   
            case "Four Corners":
   //Four Corners
   JToggleButton[] corners = {p2b1, p2b5, p2o1, p2o5};
   if(checkPattern(corners)){
         endGame("Player 2 BINGO! Four Corners");
   } break;
   
            case "X Pattern":
   //X Pattern
   JToggleButton[] diagonal01 = {p2b1, p2i2,FREE2, p2g4, p2o5};
   JToggleButton[] diagonal02 = {p2b5, p2i4,FREE2, p2g2, p2o1};
   if (checkPattern(diagonal01)&& checkPattern(diagonal02)){
        endGame("Player 2 BINGO! X Pattern ");  
   }
   break;
   
    case "Full Block":
   //Full Block
   JToggleButton[]allButtons = {
       p2b1, p2b2, p2b3, p2b4, p2b5,
       p2i1, p2i2, p2i3, p2i4, p2i5,
       p2n1, p2n2, FREE2, p2n4, p2n5,
       p2g1, p2g2, p2g3, p2g4, p2g5,
       p2o1, p2o2, p2o3, p2o4, p2o5};
   
   if (checkPattern(allButtons)){
        endGame("Player 2 BINGO! Full Block");
   } break;
   
    }
    }
    
    class CircleButton extends JButton{
        public CircleButton(String text, Color bgColor){
            super(text);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setPreferredSize(new Dimension (60,60));
            setFont(new Font("Comic Sans MS", Font.BOLD, 20));
            setForeground(Color.BLACK);
            setBackground(bgColor);
        }
        
        //number draw
        protected void paintComponent(Graphics g){
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            g2.setColor(getBackground());
            g2.fillOval(0,0,getWidth(),getHeight());
            
            g2.setColor(Color.BLACK);
            g2.drawOval(0,0,getWidth()-1,getHeight()-1);
            
            FontMetrics fm = g2.getFontMetrics();
            int textWidth = fm.stringWidth(getText());
            int textHeight = fm.getAscent();
            g2.setColor(getForeground());
            g2.drawString(getText(),
                    (getWidth()-textWidth)/2,
                     (getHeight()+textHeight)/2-4);
                     
                     g2.dispose();
            
        }
    }
        // color coding per number or column
        private Color getBallColor(int number){
            if (number <=15) return (new java.awt.Color(207, 236, 243)); //blue
            else if (number <=30) return (new java.awt.Color(249, 178, 215)); //pink
            else if (number <=45) return (new java.awt.Color(218, 249, 222)); //green
            else if (number <=60) return (new java.awt.Color(246, 255, 220)); //yellow
            else return (new java.awt.Color(183, 163, 227)); //purple
    }
        
        private void showDrawnNumber(int number){
            CircleButton ball = new CircleButton(String.valueOf(number), getBallColor(number));
            ball.setEnabled(false);
            
            drawnPanel.add(ball,0);
            drawnPanel.revalidate();
            drawnPanel.repaint();
            
            if(drawnPanel.getComponentCount() > 13){
                drawnPanel.remove(13);
            }
        }
        
        private void enableDrawnNumbers(){
            
            JToggleButton[] allP1={
                p1b1, p1b2, p1b3, p1b4, p1b5,
                p1i1, p1i2, p1i3, p1i4, p1i5,
                p1n1, p1n2, Free1, p1n4, p1n5,
                p1g1, p1g2, p1g3, p1g4, p1g5,
                p1o1, p1o2, p1o3, p1o4, p1o5
            };
            
            //madisable mga buttons
            for(JToggleButton btn: allP1){
            btn.addActionListener(e->{
                if(gameOver) return;
                try{
                    int num = Integer.parseInt(btn.getText());
                    if (drawnSet.contains(num)&& btn.isSelected()){
                        btn.setBackground(new java.awt.Color(240,132,189)); //color ng highlight ng p1
                        checkAllPatternPlayer1();
                    } else{
                        btn.setSelected(false);
                    }
                }
                catch (NumberFormatException ex){
                }
            });
        }
    }
        
        // para maging bot ang kalaban ng player
        private void botPlayer (int drawnNumber){
                
            if(gameOver) return;
            
                JToggleButton[] allP2 = {
                p2b1, p2b2, p2b3, p2b4, p2b5,
                p2i1, p2i2, p2i3, p2i4, p2i5,
                p2n1, p2n2, FREE2, p2n4, p2n5,
                p2g1, p2g2, p2g3, p2g4, p2g5,
                p2o1, p2o2, p2o3, p2o4, p2o5
            };
                for(JToggleButton btn : allP2){
                    if(btn == FREE2) continue;
                    try {
                        int num = Integer.parseInt(btn.getText());
                        if(num==drawnNumber && !btn.isSelected()){
                            btn.setSelected(true);
                            btn.setBackground(new java.awt.Color(177,89,195)); //highlight para sa p2
                        }
                    }
                    catch (NumberFormatException ex){
                        
                    }
                }
                if(!gameOver){
                     checkAllPatternPlayer2();
                }
        }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        TITLE = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        Shuffling = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        Player2 = new javax.swing.JLabel();
        Player1 = new javax.swing.JLabel();
        PatternLabel = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        p1b1 = new javax.swing.JToggleButton();
        p1i1 = new javax.swing.JToggleButton();
        p1n1 = new javax.swing.JToggleButton();
        p1g1 = new javax.swing.JToggleButton();
        p1o1 = new javax.swing.JToggleButton();
        p1b2 = new javax.swing.JToggleButton();
        p1i2 = new javax.swing.JToggleButton();
        p1n2 = new javax.swing.JToggleButton();
        p1g2 = new javax.swing.JToggleButton();
        p1o2 = new javax.swing.JToggleButton();
        p1g3 = new javax.swing.JToggleButton();
        p1o3 = new javax.swing.JToggleButton();
        p1b3 = new javax.swing.JToggleButton();
        p1i3 = new javax.swing.JToggleButton();
        Free1 = new javax.swing.JToggleButton();
        p1g4 = new javax.swing.JToggleButton();
        p1o4 = new javax.swing.JToggleButton();
        p1b4 = new javax.swing.JToggleButton();
        p1i4 = new javax.swing.JToggleButton();
        p1n4 = new javax.swing.JToggleButton();
        p1g5 = new javax.swing.JToggleButton();
        p1o5 = new javax.swing.JToggleButton();
        p1b5 = new javax.swing.JToggleButton();
        p1i5 = new javax.swing.JToggleButton();
        p1n5 = new javax.swing.JToggleButton();
        jPanel6 = new javax.swing.JPanel();
        P1B = new javax.swing.JLabel();
        P1I = new javax.swing.JLabel();
        P1N = new javax.swing.JLabel();
        P1G = new javax.swing.JLabel();
        P1O = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        B = new javax.swing.JLabel();
        I = new javax.swing.JLabel();
        N = new javax.swing.JLabel();
        G = new javax.swing.JLabel();
        O = new javax.swing.JLabel();
        p2g2 = new javax.swing.JToggleButton();
        p2o2 = new javax.swing.JToggleButton();
        p2g3 = new javax.swing.JToggleButton();
        p2o3 = new javax.swing.JToggleButton();
        p2b3 = new javax.swing.JToggleButton();
        p2i3 = new javax.swing.JToggleButton();
        FREE2 = new javax.swing.JToggleButton();
        p2g4 = new javax.swing.JToggleButton();
        p2o4 = new javax.swing.JToggleButton();
        p2b4 = new javax.swing.JToggleButton();
        p2i4 = new javax.swing.JToggleButton();
        p2n4 = new javax.swing.JToggleButton();
        p2b1 = new javax.swing.JToggleButton();
        p2i1 = new javax.swing.JToggleButton();
        p2n1 = new javax.swing.JToggleButton();
        p2g1 = new javax.swing.JToggleButton();
        p2o1 = new javax.swing.JToggleButton();
        p2b2 = new javax.swing.JToggleButton();
        p2i2 = new javax.swing.JToggleButton();
        p2n2 = new javax.swing.JToggleButton();
        p2g5 = new javax.swing.JToggleButton();
        p2o5 = new javax.swing.JToggleButton();
        p2b5 = new javax.swing.JToggleButton();
        p2i5 = new javax.swing.JToggleButton();
        p2n5 = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel4.setBackground(new java.awt.Color(112, 118, 144));

        TITLE.setBackground(new java.awt.Color(204, 204, 255));
        TITLE.setFont(new java.awt.Font("Comic Sans MS", 1, 100)); // NOI18N
        TITLE.setForeground(new java.awt.Color(210, 235, 255));
        TITLE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TITLE.setText("BINGO GAME");
        TITLE.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jPanel3.setBackground(new java.awt.Color(235, 230, 248));

        Shuffling.setFont(new java.awt.Font("Lucida Sans", 3, 36)); // NOI18N
        Shuffling.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        jLabel1.setFont(new java.awt.Font("Lucida Sans", 1, 18)); // NOI18N
        jLabel1.setText("NUMBERS DRAWN:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(338, 338, 338))
            .addComponent(Shuffling)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Shuffling, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        Player2.setFont(new java.awt.Font("Lucida Sans", 1, 18)); // NOI18N
        Player2.setForeground(new java.awt.Color(200, 180, 230));
        Player2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Player2.setText("Player 2: ");

        Player1.setFont(new java.awt.Font("Lucida Sans", 1, 18)); // NOI18N
        Player1.setForeground(new java.awt.Color(255, 182, 210));
        Player1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Player1.setText("Player 1: ");

        PatternLabel.setFont(new java.awt.Font("Lucida Sans", 3, 24)); // NOI18N
        PatternLabel.setForeground(new java.awt.Color(255, 240, 150));
        PatternLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PatternLabel.setText("jbl");

        jPanel5.setBackground(new java.awt.Color(202, 89, 149));
        jPanel5.setPreferredSize(new java.awt.Dimension(400, 1426));

        p1b1.setBackground(new java.awt.Color(207, 236, 243));
        p1b1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1b1.addActionListener(this::p1b1ActionPerformed);

        p1i1.setBackground(new java.awt.Color(249, 178, 215));
        p1i1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1i1.addActionListener(this::p1i1ActionPerformed);

        p1n1.setBackground(new java.awt.Color(218, 249, 222));
        p1n1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1n1.addActionListener(this::p1n1ActionPerformed);

        p1g1.setBackground(new java.awt.Color(246, 255, 220));
        p1g1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1g1.addActionListener(this::p1g1ActionPerformed);

        p1o1.setBackground(new java.awt.Color(235, 214, 251));
        p1o1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1o1.addActionListener(this::p1o1ActionPerformed);

        p1b2.setBackground(new java.awt.Color(207, 236, 243));
        p1b2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1b2.addActionListener(this::p1b2ActionPerformed);

        p1i2.setBackground(new java.awt.Color(249, 178, 215));
        p1i2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1i2.addActionListener(this::p1i2ActionPerformed);

        p1n2.setBackground(new java.awt.Color(218, 249, 222));
        p1n2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1n2.addActionListener(this::p1n2ActionPerformed);

        p1g2.setBackground(new java.awt.Color(246, 255, 220));
        p1g2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1g2.addActionListener(this::p1g2ActionPerformed);

        p1o2.setBackground(new java.awt.Color(235, 214, 251));
        p1o2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1o2.addActionListener(this::p1o2ActionPerformed);

        p1g3.setBackground(new java.awt.Color(246, 255, 220));
        p1g3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1g3.addActionListener(this::p1g3ActionPerformed);

        p1o3.setBackground(new java.awt.Color(235, 214, 251));
        p1o3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1o3.addActionListener(this::p1o3ActionPerformed);

        p1b3.setBackground(new java.awt.Color(207, 236, 243));
        p1b3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1b3.addActionListener(this::p1b3ActionPerformed);

        p1i3.setBackground(new java.awt.Color(249, 178, 215));
        p1i3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1i3.addActionListener(this::p1i3ActionPerformed);

        Free1.setBackground(new java.awt.Color(218, 249, 222));
        Free1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Free1.setText("FREE");
        Free1.addActionListener(this::Free1ActionPerformed);

        p1g4.setBackground(new java.awt.Color(246, 255, 220));
        p1g4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1g4.addActionListener(this::p1g4ActionPerformed);

        p1o4.setBackground(new java.awt.Color(235, 214, 251));
        p1o4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1o4.addActionListener(this::p1o4ActionPerformed);

        p1b4.setBackground(new java.awt.Color(207, 236, 243));
        p1b4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1b4.addActionListener(this::p1b4ActionPerformed);

        p1i4.setBackground(new java.awt.Color(249, 178, 215));
        p1i4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1i4.addActionListener(this::p1i4ActionPerformed);

        p1n4.setBackground(new java.awt.Color(218, 249, 222));
        p1n4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1n4.addActionListener(this::p1n4ActionPerformed);

        p1g5.setBackground(new java.awt.Color(246, 255, 220));
        p1g5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1g5.addActionListener(this::p1g5ActionPerformed);

        p1o5.setBackground(new java.awt.Color(235, 214, 251));
        p1o5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1o5.addActionListener(this::p1o5ActionPerformed);

        p1b5.setBackground(new java.awt.Color(207, 236, 243));
        p1b5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1b5.addActionListener(this::p1b5ActionPerformed);

        p1i5.setBackground(new java.awt.Color(249, 178, 215));
        p1i5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1i5.addActionListener(this::p1i5ActionPerformed);

        p1n5.setBackground(new java.awt.Color(218, 249, 222));
        p1n5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p1n5.addActionListener(this::p1n5ActionPerformed);

        jPanel6.setBackground(new java.awt.Color(240, 132, 189));
        jPanel6.setPreferredSize(new java.awt.Dimension(300, 60));

        P1B.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        P1B.setForeground(new java.awt.Color(207, 236, 243));
        P1B.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        P1B.setText("B");

        P1I.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        P1I.setForeground(new java.awt.Color(249, 178, 215));
        P1I.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        P1I.setText("I");

        P1N.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        P1N.setForeground(new java.awt.Color(218, 249, 222));
        P1N.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        P1N.setText("N");

        P1G.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        P1G.setForeground(new java.awt.Color(246, 255, 220));
        P1G.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        P1G.setText("G");

        P1O.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        P1O.setForeground(new java.awt.Color(235, 214, 251));
        P1O.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        P1O.setText("O");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(P1B, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(P1I, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(P1N, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(P1G, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(P1O, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(P1B)
                    .addComponent(P1I)
                    .addComponent(P1N)
                    .addComponent(P1G)
                    .addComponent(P1O))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(p1b1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1i1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1n1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1g1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1o1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(p1b2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1i2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1n2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1g2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1o2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(p1b3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1i3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(Free1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1g3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1o3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(p1b4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1i4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1n4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1g4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1o4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(p1b5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1i5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1n5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1g5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p1o5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p1b1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1i1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1n1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1g1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1o1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p1b2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1i2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1n2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1g2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1o2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(p1b3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p1i3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p1g3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p1o3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Free1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p1b4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1i4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1n4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1g4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1o4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p1b5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1i5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1n5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1g5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p1o5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(93, 28, 106));
        jPanel1.setMaximumSize(new java.awt.Dimension(400, 1426));
        jPanel1.setPreferredSize(new java.awt.Dimension(400, 1426));

        jPanel2.setBackground(new java.awt.Color(177, 89, 195));
        jPanel2.setPreferredSize(new java.awt.Dimension(300, 60));

        B.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        B.setForeground(new java.awt.Color(207, 236, 243));
        B.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        B.setText("B");

        I.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        I.setForeground(new java.awt.Color(249, 178, 215));
        I.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        I.setText("I");

        N.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        N.setForeground(new java.awt.Color(218, 249, 222));
        N.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        N.setText("N");

        G.setBackground(new java.awt.Color(246, 255, 220));
        G.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        G.setForeground(new java.awt.Color(246, 255, 220));
        G.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        G.setText("G");

        O.setFont(new java.awt.Font("Comic Sans MS", 1, 48)); // NOI18N
        O.setForeground(new java.awt.Color(235, 214, 251));
        O.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        O.setText("O");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(B, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(I, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(N, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(G, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(O, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(B)
                    .addComponent(I)
                    .addComponent(N)
                    .addComponent(G)
                    .addComponent(O))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        p2g2.setBackground(new java.awt.Color(246, 255, 220));
        p2g2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2g2.addActionListener(this::p2g2ActionPerformed);

        p2o2.setBackground(new java.awt.Color(235, 214, 251));
        p2o2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2o2.addActionListener(this::p2o2ActionPerformed);

        p2g3.setBackground(new java.awt.Color(246, 255, 220));
        p2g3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2g3.addActionListener(this::p2g3ActionPerformed);

        p2o3.setBackground(new java.awt.Color(235, 214, 251));
        p2o3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2o3.addActionListener(this::p2o3ActionPerformed);

        p2b3.setBackground(new java.awt.Color(207, 236, 243));
        p2b3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2b3.addActionListener(this::p2b3ActionPerformed);

        p2i3.setBackground(new java.awt.Color(249, 178, 215));
        p2i3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2i3.addActionListener(this::p2i3ActionPerformed);

        FREE2.setBackground(new java.awt.Color(218, 249, 222));
        FREE2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        FREE2.setText("FREE");
        FREE2.addActionListener(this::FREE2ActionPerformed);

        p2g4.setBackground(new java.awt.Color(246, 255, 220));
        p2g4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2g4.addActionListener(this::p2g4ActionPerformed);

        p2o4.setBackground(new java.awt.Color(235, 214, 251));
        p2o4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2o4.addActionListener(this::p2o4ActionPerformed);

        p2b4.setBackground(new java.awt.Color(207, 236, 243));
        p2b4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2b4.addActionListener(this::p2b4ActionPerformed);

        p2i4.setBackground(new java.awt.Color(249, 178, 215));
        p2i4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2i4.addActionListener(this::p2i4ActionPerformed);

        p2n4.setBackground(new java.awt.Color(218, 249, 222));
        p2n4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2n4.addActionListener(this::p2n4ActionPerformed);

        p2b1.setBackground(new java.awt.Color(207, 236, 243));
        p2b1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2b1.addActionListener(this::p2b1ActionPerformed);

        p2i1.setBackground(new java.awt.Color(249, 178, 215));
        p2i1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2i1.addActionListener(this::p2i1ActionPerformed);

        p2n1.setBackground(new java.awt.Color(218, 249, 222));
        p2n1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2n1.addActionListener(this::p2n1ActionPerformed);

        p2g1.setBackground(new java.awt.Color(246, 255, 220));
        p2g1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2g1.addActionListener(this::p2g1ActionPerformed);

        p2o1.setBackground(new java.awt.Color(235, 214, 251));
        p2o1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2o1.addActionListener(this::p2o1ActionPerformed);

        p2b2.setBackground(new java.awt.Color(207, 236, 243));
        p2b2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2b2.addActionListener(this::p2b2ActionPerformed);

        p2i2.setBackground(new java.awt.Color(249, 178, 215));
        p2i2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2i2.addActionListener(this::p2i2ActionPerformed);

        p2n2.setBackground(new java.awt.Color(218, 249, 222));
        p2n2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2n2.addActionListener(this::p2n2ActionPerformed);

        p2g5.setBackground(new java.awt.Color(246, 255, 220));
        p2g5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2g5.addActionListener(this::p2g5ActionPerformed);

        p2o5.setBackground(new java.awt.Color(235, 214, 251));
        p2o5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2o5.addActionListener(this::p2o5ActionPerformed);

        p2b5.setBackground(new java.awt.Color(207, 236, 243));
        p2b5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2b5.addActionListener(this::p2b5ActionPerformed);

        p2i5.setBackground(new java.awt.Color(249, 178, 215));
        p2i5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2i5.addActionListener(this::p2i5ActionPerformed);

        p2n5.setBackground(new java.awt.Color(218, 249, 222));
        p2n5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        p2n5.addActionListener(this::p2n5ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(p2b1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2i1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2n1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2g1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2o1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(p2b2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2i2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2n2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2g2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2o2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(p2b3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2i3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(FREE2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2g3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2o3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(p2b4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2i4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2n4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2g4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(p2o4, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(p2b5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p2i5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p2n5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p2g5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p2o5, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p2b1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2i1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2n1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2g1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2o1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p2b2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2i2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2n2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2g2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2o2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(p2b3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p2i3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p2g3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(p2o3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(FREE2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p2b4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2i4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2n4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2g4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2o4, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(p2b5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2i5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2n5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2g5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(p2o5, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TITLE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Player1, javax.swing.GroupLayout.PREFERRED_SIZE, 388, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 413, Short.MAX_VALUE)
                            .addComponent(Player2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(PatternLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(22, 22, 22))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(TITLE, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Player1)
                    .addComponent(Player2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PatternLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void p2g2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2g2ActionPerformed
           
    }//GEN-LAST:event_p2g2ActionPerformed

    private void p2o2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2o2ActionPerformed
            
    }//GEN-LAST:event_p2o2ActionPerformed

    private void p2g3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2g3ActionPerformed
          
    }//GEN-LAST:event_p2g3ActionPerformed

    private void p2o3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2o3ActionPerformed
       
    }//GEN-LAST:event_p2o3ActionPerformed

    private void p2b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2b3ActionPerformed
        
    }//GEN-LAST:event_p2b3ActionPerformed

    private void p2i3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2i3ActionPerformed
           
    }//GEN-LAST:event_p2i3ActionPerformed

    private void FREE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FREE2ActionPerformed
      
    }//GEN-LAST:event_FREE2ActionPerformed

    private void p2g4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2g4ActionPerformed
      
    }//GEN-LAST:event_p2g4ActionPerformed

    private void p2o4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2o4ActionPerformed
      
    }//GEN-LAST:event_p2o4ActionPerformed

    private void p2b4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2b4ActionPerformed
            
    }//GEN-LAST:event_p2b4ActionPerformed

    private void p2i4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2i4ActionPerformed
          
    }//GEN-LAST:event_p2i4ActionPerformed

    private void p2n4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2n4ActionPerformed
           
    }//GEN-LAST:event_p2n4ActionPerformed

    private void p2b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2b1ActionPerformed
       
    }//GEN-LAST:event_p2b1ActionPerformed

    private void p2i1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2i1ActionPerformed
            
    }//GEN-LAST:event_p2i1ActionPerformed

    private void p2n1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2n1ActionPerformed
           
    }//GEN-LAST:event_p2n1ActionPerformed

    private void p2g1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2g1ActionPerformed

    }//GEN-LAST:event_p2g1ActionPerformed

    private void p2o1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2o1ActionPerformed
            
    }//GEN-LAST:event_p2o1ActionPerformed

    private void p2b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2b2ActionPerformed
      
    }//GEN-LAST:event_p2b2ActionPerformed

    private void p2i2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2i2ActionPerformed
          
    }//GEN-LAST:event_p2i2ActionPerformed

    private void p2n2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2n2ActionPerformed
            
    }//GEN-LAST:event_p2n2ActionPerformed

    private void p2g5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2g5ActionPerformed
       
    }//GEN-LAST:event_p2g5ActionPerformed

    private void p2o5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2o5ActionPerformed
          
    }//GEN-LAST:event_p2o5ActionPerformed

    private void p2b5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2b5ActionPerformed
          
    }//GEN-LAST:event_p2b5ActionPerformed

    private void p2i5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2i5ActionPerformed
           
    }//GEN-LAST:event_p2i5ActionPerformed

    private void p2n5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p2n5ActionPerformed
            
    }//GEN-LAST:event_p2n5ActionPerformed

    private void p1b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1b1ActionPerformed
       
    }//GEN-LAST:event_p1b1ActionPerformed

    private void p1i1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1i1ActionPerformed
        
    }//GEN-LAST:event_p1i1ActionPerformed

    private void p1n1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1n1ActionPerformed
      
    }//GEN-LAST:event_p1n1ActionPerformed

    private void p1g1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1g1ActionPerformed
       
    }//GEN-LAST:event_p1g1ActionPerformed

    private void p1o1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1o1ActionPerformed
        
    }//GEN-LAST:event_p1o1ActionPerformed

    private void p1b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1b2ActionPerformed
        
    }//GEN-LAST:event_p1b2ActionPerformed

    private void p1i2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1i2ActionPerformed
        
    }//GEN-LAST:event_p1i2ActionPerformed

    private void p1n2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1n2ActionPerformed
    
    }//GEN-LAST:event_p1n2ActionPerformed

    private void p1g2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1g2ActionPerformed
        
    }//GEN-LAST:event_p1g2ActionPerformed

    private void p1o2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1o2ActionPerformed
        
    }//GEN-LAST:event_p1o2ActionPerformed

    private void p1g3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1g3ActionPerformed
      
    }//GEN-LAST:event_p1g3ActionPerformed

    private void p1o3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1o3ActionPerformed
        
    }//GEN-LAST:event_p1o3ActionPerformed

    private void p1b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1b3ActionPerformed
       
    }//GEN-LAST:event_p1b3ActionPerformed

    private void p1i3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1i3ActionPerformed
       
    }//GEN-LAST:event_p1i3ActionPerformed

    private void Free1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Free1ActionPerformed
        
    }//GEN-LAST:event_Free1ActionPerformed

    private void p1g4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1g4ActionPerformed
       
    }//GEN-LAST:event_p1g4ActionPerformed

    private void p1o4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1o4ActionPerformed
       
    }//GEN-LAST:event_p1o4ActionPerformed

    private void p1b4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1b4ActionPerformed
      
    }//GEN-LAST:event_p1b4ActionPerformed

    private void p1i4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1i4ActionPerformed
       
    }//GEN-LAST:event_p1i4ActionPerformed

    private void p1n4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1n4ActionPerformed
        
    }//GEN-LAST:event_p1n4ActionPerformed

    private void p1g5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1g5ActionPerformed
     
    }//GEN-LAST:event_p1g5ActionPerformed

    private void p1o5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1o5ActionPerformed
       
    }//GEN-LAST:event_p1o5ActionPerformed

    private void p1b5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1b5ActionPerformed
     
    }//GEN-LAST:event_p1b5ActionPerformed

    private void p1i5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1i5ActionPerformed
       
    }//GEN-LAST:event_p1i5ActionPerformed

    private void p1n5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p1n5ActionPerformed

    }//GEN-LAST:event_p1n5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Bingo_Frame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel B;
    private javax.swing.JToggleButton FREE2;
    private javax.swing.JToggleButton Free1;
    private javax.swing.JLabel G;
    private javax.swing.JLabel I;
    private javax.swing.JLabel N;
    private javax.swing.JLabel O;
    private javax.swing.JLabel P1B;
    private javax.swing.JLabel P1G;
    private javax.swing.JLabel P1I;
    private javax.swing.JLabel P1N;
    private javax.swing.JLabel P1O;
    private javax.swing.JLabel PatternLabel;
    private javax.swing.JLabel Player1;
    private javax.swing.JLabel Player2;
    private javax.swing.JLabel Shuffling;
    private javax.swing.JLabel TITLE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JToggleButton p1b1;
    private javax.swing.JToggleButton p1b2;
    private javax.swing.JToggleButton p1b3;
    private javax.swing.JToggleButton p1b4;
    private javax.swing.JToggleButton p1b5;
    private javax.swing.JToggleButton p1g1;
    private javax.swing.JToggleButton p1g2;
    private javax.swing.JToggleButton p1g3;
    private javax.swing.JToggleButton p1g4;
    private javax.swing.JToggleButton p1g5;
    private javax.swing.JToggleButton p1i1;
    private javax.swing.JToggleButton p1i2;
    private javax.swing.JToggleButton p1i3;
    private javax.swing.JToggleButton p1i4;
    private javax.swing.JToggleButton p1i5;
    private javax.swing.JToggleButton p1n1;
    private javax.swing.JToggleButton p1n2;
    private javax.swing.JToggleButton p1n4;
    private javax.swing.JToggleButton p1n5;
    private javax.swing.JToggleButton p1o1;
    private javax.swing.JToggleButton p1o2;
    private javax.swing.JToggleButton p1o3;
    private javax.swing.JToggleButton p1o4;
    private javax.swing.JToggleButton p1o5;
    private javax.swing.JToggleButton p2b1;
    private javax.swing.JToggleButton p2b2;
    private javax.swing.JToggleButton p2b3;
    private javax.swing.JToggleButton p2b4;
    private javax.swing.JToggleButton p2b5;
    private javax.swing.JToggleButton p2g1;
    private javax.swing.JToggleButton p2g2;
    private javax.swing.JToggleButton p2g3;
    private javax.swing.JToggleButton p2g4;
    private javax.swing.JToggleButton p2g5;
    private javax.swing.JToggleButton p2i1;
    private javax.swing.JToggleButton p2i2;
    private javax.swing.JToggleButton p2i3;
    private javax.swing.JToggleButton p2i4;
    private javax.swing.JToggleButton p2i5;
    private javax.swing.JToggleButton p2n1;
    private javax.swing.JToggleButton p2n2;
    private javax.swing.JToggleButton p2n4;
    private javax.swing.JToggleButton p2n5;
    private javax.swing.JToggleButton p2o1;
    private javax.swing.JToggleButton p2o2;
    private javax.swing.JToggleButton p2o3;
    private javax.swing.JToggleButton p2o4;
    private javax.swing.JToggleButton p2o5;
    // End of variables declaration//GEN-END:variables
}
