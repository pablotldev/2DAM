package es.instituto.ejercicio8;

import es.instituto.utils.Colors;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Ejercicio8App extends Application {

  private static final long MS_HILO_1 = 500;
  private static final long MS_HILO_2 = 800;

  private MyHilo thread1;
  private MyHilo thread2;

  private Button btnStart;
  private Button btnReanudar1;
  private Button btnSuspender1;
  private Button btnReanudar2;
  private Button btnSuspender2;
  private Button btnEnd;

  private Label lblCounter1;
  private Label lblCounter2;
  private Label lblStatus1;
  private Label lblStatus2;

  private Timeline counterUpdater;
  private boolean ended;

  @Override
  public void start(Stage stage) {
    btnStart = createButton("ComenzarProceso", 180);
    btnStart.setOnAction(e -> startProcess());

    lblCounter1 = createCounter();
    lblCounter2 = createCounter();

    lblStatus1 = createStatus("Hilo1 sin iniciar");
    lblStatus2 = createStatus("Hilo2 sin iniciar");

    btnReanudar1 = createButton("Reanudar", 105);
    btnReanudar1.setDisable(true);
    btnReanudar1.setOnAction(e -> resumeThread(thread1, lblStatus1));

    btnSuspender1 = createButton("Suspender", 105);
    btnSuspender1.setDisable(true);
    btnSuspender1.setOnAction(e -> suspendThread(thread1, lblStatus1));

    btnReanudar2 = createButton("Reanudar", 105);
    btnReanudar2.setDisable(true);
    btnReanudar2.setOnAction(e -> resumeThread(thread2, lblStatus2));

    btnSuspender2 = createButton("Suspender", 105);
    btnSuspender2.setDisable(true);
    btnSuspender2.setOnAction(e -> suspendThread(thread2, lblStatus2));

    VBox column1 = new VBox(12, btnReanudar1, btnSuspender1, lblCounter1, lblStatus1);
    column1.setAlignment(Pos.CENTER);
    VBox.setMargin(lblStatus1, new Insets(18, 0, 0, 0));

    VBox column2 = new VBox(12, btnReanudar2, btnSuspender2, lblCounter2, lblStatus2);
    column2.setAlignment(Pos.CENTER);
    VBox.setMargin(lblStatus2, new Insets(18, 0, 0, 0));

    HBox columns = new HBox(80, column1, column2);
    columns.setAlignment(Pos.CENTER);

    btnEnd = createButton("Finalizar Proceso", 180);
    btnEnd.setDisable(true);
    btnEnd.setOnAction(e -> endProcess());

    VBox root = new VBox(22, btnStart, columns, btnEnd);
    root.setAlignment(Pos.CENTER);
    root.setPadding(new Insets(20, 40, 20, 40));
    root.setStyle("-fx-background-color: #f0f0f0;");

    stage.setTitle("EJECUTAR, SUSPENDER y REANUDAR HILOS");
    stage.setScene(new Scene(root, 560, 360));
    stage.setResizable(false);
    stage.setOnCloseRequest(e -> endProcess());
    stage.show();
  }

  private Button createButton(String text, double width) {
    Button button = new Button(text);
    button.setPrefWidth(width);
    return button;
  }

  private Label createCounter() {
    Label counter = new Label("");
    counter.setMinSize(105, 22);
    counter.setPrefSize(105, 22);
    counter.setMaxSize(105, 22);
    counter.setAlignment(Pos.CENTER_LEFT);
    counter.setStyle("-fx-background-color: white; -fx-padding: 0 0 0 4px;");
    return counter;
  }

  private Label createStatus(String text) {
    Label status = new Label(text);
    status.setMinWidth(120);
    status.setAlignment(Pos.CENTER);
    status.setStyle("-fx-font-size: 12px;");
    return status;
  }

  private void startProcess() {
    if (thread1 != null)
      return;

    thread1 = new MyHilo("Hilo1", MS_HILO_1);
    thread2 = new MyHilo("Hilo2", MS_HILO_2);
    thread1.start();
    thread2.start();

    startCounterUpdater();
    updateCounters();

    btnStart.setDisable(true);
    btnReanudar1.setDisable(false);
    btnSuspender1.setDisable(false);
    btnReanudar2.setDisable(false);
    btnSuspender2.setDisable(false);
    btnEnd.setDisable(false);

    lblStatus1.setText("Hilo1 Corriendo");
    lblStatus2.setText("Hilo2 Corriendo");
  }

  private void startCounterUpdater() {
    counterUpdater = new Timeline(new KeyFrame(Duration.millis(100), e -> updateCounters()));
    counterUpdater.setCycleCount(Animation.INDEFINITE);
    counterUpdater.play();
  }

  private void updateCounters() {
    if (thread1 != null)
      lblCounter1.setText(String.valueOf(thread1.getCount()));
    if (thread2 != null)
      lblCounter2.setText(String.valueOf(thread2.getCount()));
  }

  private void suspendThread(MyHilo thread, Label status) {
    if (thread == null || ended)
      return;

    thread.Suspende();
    status.setText(thread.getName() + " suspendido");
  }

  private void resumeThread(MyHilo thread, Label status) {
    if (thread == null || ended)
      return;

    thread.Reanuda();
    status.setText(thread.getName() + " Corriendo");
  }

  private void endProcess() {
    if (ended)
      return;
    ended = true;

    if (counterUpdater != null)
      counterUpdater.stop();

    if (thread1 != null && thread2 != null) {
      thread1.Termina();
      thread2.Termina();
      thread1.Reanuda();
      thread2.Reanuda();

      try {
        thread1.join();
        thread2.join();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.println(Colors.RED + "Se interrumpió la espera de los hilos");
      }

      updateCounters();
      System.out.println(Colors.CYAN + "Valor final del hilo 1: " + Colors.PURPLE + thread1.getCount());
      System.out.println(Colors.CYAN + "Valor final del hilo 2: " + Colors.PURPLE + thread2.getCount());

      lblStatus1.setText("Hilo1 finalizado");
      lblStatus2.setText("Hilo2 finalizado");
    }

    btnStart.setDisable(true);
    btnReanudar1.setDisable(true);
    btnSuspender1.setDisable(true);
    btnReanudar2.setDisable(true);
    btnSuspender2.setDisable(true);
    btnEnd.setDisable(true);
  }

  @Override
  public void stop() throws Exception {
    endProcess();
  }

  public static void main(String[] args) {
    launch(args);
  }

}
