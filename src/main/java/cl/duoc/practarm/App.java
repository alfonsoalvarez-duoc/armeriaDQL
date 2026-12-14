package cl.duoc.practarm;

import cl.duoc.practarm.dao.VentaDAOMySql;
import cl.duoc.practarm.repository.VentaRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static VentaRepository repositorio;

    @Override
    public void start(Stage stage) throws IOException {
        repositorio = new VentaRepository(new VentaDAOMySql());

        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/main-view.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);

        stage.setTitle("Armería El Diablo Quizá Llora - Registro de ventas");
        stage.setScene(scene);
        stage.show();
    }

    public static VentaRepository getRepositorio() {
        return repositorio;
    }
}