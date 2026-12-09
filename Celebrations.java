package extendedapplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import javafx.animation.AnimationTimer;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Celebrations extends Application {

	public static void main(String[] args) {
		launch(args);

	}
	void showArtificialFires(Pane pn) {
		
	}
	XYChart.Series<String, Number> primeser = new XYChart.Series<String, Number>();
	XYChart.Series<String, Number> incrementser = new XYChart.Series<String, Number>();

	@Override
	public void start(Stage stg) throws Exception {
		 Pane np = showPrimeNumberSeeker();
		 int w =1400, h=750;
		 np.setPrefSize(w, h);
		 Random r = new Random();
		 np.setStyle("-fx-background-color: linear-gradient(to bottom, #FFCCE6, #FFCCCC);");
		 
		 //np.getChildren().add(throwArtificialFire(500,800,0.5,12,0,200,100,np));
		 Timeline tm = new Timeline();
		 for(int i=0;i<10;i++) {
			 tm.getKeyFrames().add(new KeyFrame(Duration.millis(i*5000+1), e->throwFire(np,r)));
			
		 }
		 tm.play();
		 Scene sc = new Scene(np);
		 stg.setScene(sc);
		 stg.show();
		
	}
	void throwFire(Pane np, Random r) {
		for (int i =0; i<10;i++) {try {
			 np.getChildren().add(throwArtificialFire(r.nextDouble(200,1000),r.nextDouble(800,1200),r.nextDouble(-3,3),r.nextDouble(10,20),r.nextInt(3),200,r.nextInt(100,300),np));
		}catch(Exception ex ) {}
		 }
	}
	Pane throwArtificialFire(double lx, double ly, double xdis,double ydis,int style, int numberOfExplosionParticles, int explosiony,Pane father) {
		Pane np = new Pane();
		np.setPrefSize(10, 10);
		np.setShape(new Circle(45));
		np.setLayoutX(lx);np.setLayoutY(ly);
		String bg= (style==0)? "-fx-background-color: linear-gradient(to top right, #B3CCFF, #F2F2F2, #B3CCFF);":
				(style==1)? "-fx-background-color: linear-gradient(to top right, #CC3333, #FF9999, #CC3333);" : "-fx-background-color: linear-gradient(to bottom, #99CC99, #14CE55, #99CC99);";
		np.setStyle(bg);
		Timeline up = new Timeline(new KeyFrame(Duration.millis(50),e->{np.setLayoutY(np.getLayoutY()-ydis);np.setLayoutX(np.getLayoutX()-xdis);if(np.getLayoutY()<explosiony&&np.getLayoutY()>explosiony-(ydis+1)) {
			np.setOpacity(0);
			showArtificialFireParts(50,  father, np,np.getLayoutX(),np.getLayoutY());
		}}));
		up.setCycleCount(400);up.play();
		return np;
	}
	void showArtificialFireParts(int numberOfParticles,  Pane father, Pane artificialFire, double layx,double layy) {
		Random r = new Random();
		Pane [] particles = new Pane [numberOfParticles];
		String [] styles = ("-fx-background-color: linear-gradient(to top right, #B3CCFF, #F2F2F2, #B3CCFF);/-fx-background-color: linear-gradient(to top right, #CC3333, #FF9999, #CC3333);/-fx-background-color: linear-gradient(to bottom, #99CC99, #14CE55, #99CC99);").split("/");

		for(int i =0;i<particles.length;i++) {
			Pane np = new Pane();
			np.setStyle(styles[r.nextInt(styles.length)]);
			np.setShape(artificialFire.getShape());
			np.setLayoutX(layx);np.setLayoutY(layy);
			double w = artificialFire.getPrefWidth()/3,  h = artificialFire.getPrefHeight()/3;
			np.setPrefSize(w, h);
			double xdis = r.nextDouble(-2,2), ydis = r.nextDouble(0,2);
			father.getChildren().add(np);
			double startxdis = r.nextDouble(-2,2), startydis = r.nextDouble(-2,2);
			Timeline spawn = new Timeline(new KeyFrame(Duration.millis(50), e->{
				np.setLayoutX(np.getLayoutX()+startxdis);				np.setLayoutY(np.getLayoutY()+startydis);

			}));
			spawn.setCycleCount(50);
			spawn.play();
			Timeline drop = new Timeline(new KeyFrame(Duration.millis(50), e->{
				np.setLayoutX(np.getLayoutX()+xdis*10);				np.setLayoutY(np.getLayoutY()+ydis*10);

			}));
			drop.setCycleCount(200);
			spawn.setOnFinished(ev->{
				drop.play();
			});
			drop.setOnFinished(ev->np.setOpacity(0));
		}
	}
	static class ColorString{
		int r=50,g=50,b=50, o=255;
		String color = "-fx-background-color: rgb("+String.format(",", r+"",g+"",b+"")+");";
	}
	static class ColorStringHex{
		
	}
    ColorString cs = new ColorString();
    List<Number> foundprimes = new ArrayList<>();
    List<Number> increments = new ArrayList<>();
    AtomicInteger c = new AtomicInteger(1);

	Pane showPrimeNumberSeeker(){
        Pane p = new Pane();

		try {
        Stage stg = new Stage();
        int w = 1180,h=710;
        
        
        String [] adjustables = {"Green","Blue","Red"};
        
        VBox slidersBox = rgbSliders(p);
        VBox slidersARGBBox = rgboSliders(p);

        slidersARGBBox.setLayoutX(350);
        p.setStyle("-fx-background-color: linear-gradient(#adcde8, #66854a, #accde8)");
        Label live = new Label("Here will be shown the process status");
        live.setStyle("-fx-font-family: 'Impact'; -fx-font-size:18 px; -fx-text-fill: linear-gradient(#542981,#29876a);");
        Label curnumber = new Label("");
        curnumber.setStyle("-fx-font-size:12 px; -fx-text-fill:white;");
		Label stateLabel = new Label(),sizeLabel = new Label();        

		CKind pc= showLivePrimeNumberChart();
		CKind cc= showLivePrimeNumberIncrementChart();
		
        new AnimationTimer() {  
            @Override public void handle(long n){
        Platform.runLater(()->{
            	int pastn= (foundprimes.size()>0) ? (int)foundprimes.get(foundprimes.size()-1): 2;
                int newn = c.incrementAndGet();
                boolean isprime=true;
                    for(int j=0;j<foundprimes.size();j++){
                        int prime = (int)foundprimes.get(j);
                        if(newn%prime==0)isprime=false;
                        
                    
                
                }
                    if(isprime&&!foundprimes.contains(newn)){foundprimes.add(newn);primeNumberFoundAnimation(p,newn);
                    //System.out.println("Found prime number: "+ newn);

                    Platform.runLater(()->{
                        live.setText("Found prime number: "+ newn);
                        primeser.getData().add(new XYChart.Data<String, Number>("PN "+newn, newn));
                        incrementser.getData().add(new XYChart.Data<String, Number>("PN "+newn, newn-pastn ));
                        increments.add(newn-pastn);
                        
                        stateLabel.setText(curnumber.getText()+" "+live.getText());
                        sizeLabel.setText("Primes thus far found: " + foundprimes.size() +"\n" 
                         +"Primes found in the past hundred: " + countLatest(100));
                        updateBounds(pc,foundprimes);
                    });
                }
                    if(newn==2) { foundprimes.add(newn);
                    
                    }

                Platform.runLater(()->{
                    curnumber.setText("Current number: " + newn);
                });
            
        });}
            

			private int countLatest(int target) {
				int latest = 0;
				int d = (int)foundprimes.get(foundprimes.size()-1);
				for(int i = 0; i<foundprimes.size();i++) {
					int prime =(int) foundprimes.get(i);
					boolean y = (d-target>0) && prime<d;
					if(y)latest++;
				}
				return latest;
			}}.start();

        showPrimeNumberChartStage(stateLabel,sizeLabel, pc, cc);
        p.getChildren().addAll(live,curnumber,new VBox(slidersBox), new VBox(slidersARGBBox));
        live.setLayoutX(200);
        live.setLayoutY(200);
        curnumber.setLayoutX(400);
        live.setLayoutY(500);
        p.setPrefSize(w,h);
		}catch(Exception ex) {ex.printStackTrace();}
        return p;
    }
	final class CKind {
		NumberAxis yAx ; XYChart cht;
		public CKind(NumberAxis yAx , XYChart cht) {
			this.yAx=yAx;this.cht=cht;
		}
	}
	private void updateBounds(CKind kind, List<Number> list) {
    		int lb = (list.size()>0) ? (int)list.get(0): 0, ub= (int) list.get(list.size()-1);
    		kind.yAx.setUpperBound(ub);kind.yAx.setLowerBound(lb);
    }
	private void showPrimeNumberChartStage(Label stateLabel, Label sizeLabel, CKind kind1, CKind kind2) {
		
		LineChart pc=(LineChart)kind1.cht; BarChart cc =(BarChart)kind2.cht;

		HBox cht = new HBox(2,pc,cc);
		HBox stateLabels = new HBox(2,stateLabel,sizeLabel);
		
		Button clearfpn = new Button("Clear prime numbers found"), clearpni= new Button ("Clear prime number increments"), clearboth = new Button (clearfpn.getText()+ " " + clearpni.getText().toLowerCase());

		clearfpn.setOnAction(ev->{foundprimes.clear();
					primeser.getData().clear();c.set(0);
					});
		clearpni.setOnAction(ev->{increments.clear(); incrementser.getData().clear();c.set(0);});
		clearboth.setOnAction(ev->{foundprimes.clear();increments.clear();primeser.getData().clear();incrementser.getData().clear();c.set(0);});
		
		Button [] databtns = {clearfpn,clearpni,clearboth};
		
		HBox databuttons = new HBox(2,databtns);
		
		BorderPane p = new BorderPane();
		p.setCenter(cht);
		
		VBox state = new VBox(stateLabels, databuttons);

		p.setBottom(state);
        p.setStyle("-fx-background-color: linear-gradient(#cdcde8, #cc854a, #accde8)");

		Scene sc = new Scene(p);
		Stage stg = new Stage();
		pc.setCreateSymbols(false);
		stg.setScene(sc);
		stg.show();
		stg.setTitle("LIVE prime number seeking chart");
	}
	private void primeNumberFoundAnimation(Pane p, int pnumber){
		Random rd = new Random();
	      Timeline animation = new Timeline();
	      Label valueLabel = new Label(pnumber+" found!");
	      valueLabel.setLayoutX(p.getPrefWidth()/2+rd.nextInt(-100,100));
	      valueLabel.setLayoutY(p.getPrefHeight()/2+rd.nextInt(-100,100));
	      valueLabel.setStyle("-fx-text-fill: linear-gradient(to bottom, gray,green, darkgreen); -fx-font-size: 22px");
	      p.getChildren().add(valueLabel);
	      for(int i=0; i<100;i++){
	        int fi =i;
	        animation.getKeyFrames().add(
	        new KeyFrame(Duration.millis(50*fi), ev->{
	          Platform.runLater(()->{
	            String [] styles =valueLabel.getStyle().split(";");
	            double fontnumber = Double.parseDouble(styles[styles.length-1].replaceAll("[^0-9.]",""));
	            String replacement = (fi<50)? (fontnumber+0.1*fi)+"":(fontnumber-0.1*fi)+"" ;
	            valueLabel.setStyle(valueLabel.getStyle().replace(fontnumber+"", replacement));
	            double displac = (fi<20) ? 0.0: 0.5;
	            valueLabel.setLayoutX(valueLabel.getLayoutX()+Math.atan(fi));
	            valueLabel.setLayoutY(valueLabel.getLayoutY()+displac);
	            
	            if(fi==55){
	            	FadeTransition ft =new FadeTransition(Duration.millis(1000),valueLabel);ft.setFromValue(1);ft.setToValue(0);ft.play();}
	          });
	        }));
	      }
	      animation.play();
	    }
	
	
	private CKind showLivePrimeNumberChart() {
		CategoryAxis cax = new CategoryAxis();NumberAxis yAx = new NumberAxis();
		LineChart <String, Number> pchart = new LineChart(cax,yAx);
		int w =500,h=400;
		pchart.getData().add(primeser);
		pchart.setPrefSize(w, h);
		yAx.setAutoRanging(false);
		
		return new CKind(yAx,pchart);
	}
	private CKind showLivePrimeNumberIncrementChart() {
		CategoryAxis cax = new CategoryAxis();NumberAxis yAx = new NumberAxis();
		BarChart <String, Number> pchart = new BarChart(cax,yAx);
		int w =500,h=400;
		pchart.getData().add(incrementser);
		pchart.setPrefSize(w, h);
		//yAx.setAutoRanging(false);

		
		return new CKind(yAx,pchart);
	}
	
	private VBox rgbSliders(Pane p) {
    	TextField tf = new TextField();
		HBox slidersBox =new HBox(2);

		try {
		Slider g= new Slider(),b=new Slider(),r =new Slider();
		 Slider [] colorsliders = {g,b,r};
	        String [] adjustables = {"Green","Blue","Red"};
        
        Pane colorPane = new Pane();
    	colorPane.setPrefSize(50, 50);
    	colorPane.setShape(new Circle(50));

        for(int i =0; i<colorsliders.length;i++) {
        	int fi =i;
        	Slider s = colorsliders[i];
        	s.setBlockIncrement(1);
        	s.setMax(255.0);
        	s.setMin(0.0);
        	Label l = new Label(adjustables[i]);
        	s.setRotate(270);
        	VBox slBox = new VBox(20,s,l);
        	
        	slidersBox.getChildren().add(slBox);
        	
        	s.valueProperty().addListener((o,ol,n)->{
        		if(fi ==0)cs.g= (int)s.valueProperty().get();        		
        		if(fi ==1)cs.b= (int)s.valueProperty().get();
        		if(fi ==2)cs.r= (int)s.valueProperty().get();
        		String color = "-fx-background-color: rgb("+cs.r+","+cs.g+","+cs.b+""+");";
        		colorPane.setStyle(color);
        		tf.setText(color);
        	});
        }
    	slidersBox.getChildren().add(colorPane);

    	//slidersBox.layoutXProperty().bind(p.widthProperty().subtract(500));
    //	slidersBox.setLayoutY(50);
    	slidersBox.setScaleX(0.7);slidersBox.setScaleY(0.7);}catch(Exception ex) {ex.printStackTrace();}
    	return new VBox(10,slidersBox,tf);
    	
	}
	private VBox rgboSliders(Pane p) {
    	TextField tf = new TextField();

		Slider g= new Slider(),b=new Slider(),r =new Slider();
		 Slider [] colorsliders = {g,b,r};
	        String [] adjustables = {"Green","Blue","Red","Opacity"};
		HBox slidersBox =new HBox(2);
        try {
        Pane colorPane = new Pane();
    	colorPane.setPrefSize(50, 50);
    	colorPane.setShape(new Circle(50));

        for(int i =0; i<colorsliders.length;i++) {
        	int fi =i;
        	Slider s = colorsliders[i];
        	s.setBlockIncrement(1);
        	s.setMax(255.0);
        	s.setMin(0.0);
        	Label l = new Label(adjustables[i]);
        	s.setRotate(270);
        	VBox slBox = new VBox(20,s,l);
        	
        	slidersBox.getChildren().add(slBox);
        	
        	s.valueProperty().addListener((o,ol,n)->{
        		if(fi ==0)cs.g= (int)s.valueProperty().get();        		
        		if(fi ==1)cs.b= (int)s.valueProperty().get();
        		if(fi ==2)cs.r= (int)s.valueProperty().get();
        		if(fi ==3)cs.o= (int)s.valueProperty().get();

        		String color = "-fx-background-color: rgb("+cs.r+","+cs.g+","+cs.b+","+cs.o+");";
        		colorPane.setStyle(color);
        		tf.setText(color);
        	});
        }
    	slidersBox.getChildren().add(colorPane);
    	//slidersBox.layoutXProperty().bind(p.widthProperty().subtract(500));
    	slidersBox.setLayoutY(150);
    	slidersBox.setScaleX(0.7);slidersBox.setScaleY(0.7);
        }catch(Exception ex) {ex.printStackTrace();}
    	return new VBox(10,slidersBox,tf);

	}

}
