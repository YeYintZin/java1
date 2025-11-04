package javaapplication1;

import java.util.ArrayList;
import java.util.List;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class JavaApplication1 extends Application {
    private int currentIndex = 0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Marathon Runner - Assignement 2 Ye Yint Zin");
        Pane root = new Pane();
        
        List<String> imgs = new ArrayList<>();
        for (int i = 1; i < 6; i++) {
            imgs.add("file:src/images/" + i + ".jpg");
        }
        Label image = new Label();
        Image img = new Image(imgs.get(0));
        ImageView imageView = new ImageView(img);
        root.getChildren().add(imageView);
        
        FadeTransition ft = new FadeTransition(Duration.millis(700), imageView);
        ft.play();
        ft.setOnFinished(e -> {
            if (currentIndex >= imgs.size()) {
                return;
            }
            imageView.setImage(new Image(imgs.get(currentIndex)));
            currentIndex++;
            ft.playFromStart();
        });
        
        Scene scene = new Scene(root, 1000, 900);
        stage.setScene(scene);
        stage.show();
    }
    
}
