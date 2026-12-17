//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries

import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

    //Variable Definition Section
    //Declare the variables used in the program
    //You can set their initial values too


    final int WIDTH = 1000;
    final int HEIGHT = 700;
    //Above sets the width and height of the program window

    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public Fish fish;
    public Shark shark;
    public Bubble bubble;


    public BufferStrategy bufferStrategy;
    public Image FishPic;
    public Image SharkPic;
    public Image SeaPic;
    public Image BubblePic;
    public int RandDy;

    //Declare the objects used in the program
    //These are things that are made up of more than one variable type


    // Main method definition
    // This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }


    // Constructor Method
    // This has the same name as the class
    // This section is the setup portion of the program
    // Initialize your variables and construct your program objects here.
    public BasicGameApp() {

        setUpGraphics();

        //variable and objects
        //create (construct) the objects needed for the game and load up
        FishPic = Toolkit.getDefaultToolkit().getImage("Fish.png"); //load the picture
        SharkPic = Toolkit.getDefaultToolkit().getImage("Shark.png"); //load the picture
        BubblePic = Toolkit.getDefaultToolkit().getImage("Bubble.png"); //load the picture
        SeaPic = Toolkit.getDefaultToolkit().getImage("Sea.png"); //load the picture
        fish = new Fish(10, 20); //where the fish begins
        shark = new Shark(40, 50);//where the shark begins
        bubble = new Bubble(30, 45);//where the bubble begins

        System.out.println(fish.dx);
        fish.dx = 5;
        RandDy = (int) (Math.random() * 10) +1;
        bubble.dy = RandDy;
        fish = new Fish(200, 500);
        shark.dy = RandDy;
        System.out.println(shark.dy);

    }// BasicGameApp()


//*******************************************************************************
//User Method Section
//
// put your code to do things here.

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {

        //for the moment we will loop things forever.
        while (true) {

            moveThings();  //move all the game objects
            render();  // paint the graphics
            pause(20); // sleep for 10 ms
        }
    }


    public void moveThings() {
        //calls the move( ) code in the objects
        fish.move();
        shark.move();
        bubble.move();
        crashing();

    }

    public void crashing() {
		if (fish.hitbox.intersects(bubble.hitbox) && fish.isCrashing == false /*&& bubble.isAlive == true*/) {

                System.out.println("crash");
			System.out.println(fish.isCrashing);


			//bubble.isAlive = true;
			fish.dx = -fish.dx;  //makes it bounce off eachother
			bubble.dx = -bubble.dx; //makes it bounce of eachother
			fish.dy = -bubble.dy;  //makes it bounce off eachother
			bubble.dy = -bubble.dy;
			//make them bigger
			fish.height = fish.height + 50;
			//make another one appear

			fish.isCrashing = true;
            if(fish.xpos > 1000-fish.width) {

                fish.xpos = 1000-fish.width-1;
            }
            if(fish.ypos > 700 - fish.height) {

                fish.ypos = 700-fish.height-1;
            }
if (fish.height > 500){
    fish.height = 500;
            fish.width = 500;

            }

            }
        if (!fish.hitbox.intersects(bubble.hitbox)) {//are astro and astro2 not touching
            fish.isCrashing = false;

        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time) {
        //sleep
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {

        }
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");

    }


    //paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);

        //draw the image of the astronaut
        g.drawImage(SeaPic, 0, 0, WIDTH, HEIGHT, null);
        g.drawImage(FishPic, fish.xpos, fish.ypos, fish.width, fish.height, null);
        g.drawImage(SharkPic, shark.xpos, shark.ypos, shark.width, shark.height, null);
        g.drawImage(BubblePic, bubble.xpos, bubble.ypos, bubble.width, bubble.height, null);
//g.drawRect(bubble.hitbox.x, bubble.hitbox.y, bubble.hitbox.width, bubble.hitbox.height);
       // g.drawRect(fish.hitbox.x, fish.hitbox.y, fish.hitbox.width, fish.hitbox.height);

        g.dispose();

        bufferStrategy.show();
    }
}