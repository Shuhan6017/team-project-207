package data_visualizer_app.view;

import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvController;
import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvViewModel;
import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvViewModelListener;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * The view of the Load From Csv Use Case.
 */
public class LoadFromCsvView extends JPanel implements ActionListener,
        LoadFromCsvViewModelListener {
  private final LoadFromCsvViewModel loadFromCsvViewModel;
  private LoadFromCsvController loadFromCsvController;

  private final JLabel titleLabel;
  private final JButton chooseFileButton;
  private final JLabel fileChosenLabel;
  private final JButton visualizeButton;

  private String selectedFilePath = "";

  /**
   * Instantiate a new LoadFromCsvView object.
   *
   * @param loadFromCsvViewModel is a LoadFromCsvViewModel.
   */
  public LoadFromCsvView(LoadFromCsvViewModel loadFromCsvViewModel) {
    this.loadFromCsvViewModel = loadFromCsvViewModel;
    this.loadFromCsvViewModel.addListener(this);

    this.setLayout(new BorderLayout(0, 20));

    this.titleLabel = new JLabel("Welcome to DataViz!", SwingConstants.CENTER);
    this.add(this.titleLabel, BorderLayout.NORTH);

    JPanel centrePanel = new JPanel();
    centrePanel.setLayout(new BoxLayout(centrePanel, BoxLayout.Y_AXIS));
    centrePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
    centrePanel.setOpaque(false);

    chooseFileButton = new JButton("Choose File");
    chooseFileButton.setOpaque(true);
    chooseFileButton.setFocusPainted(false);
    chooseFileButton.addActionListener(this::chooseFile);
    chooseFileButton.setAlignmentX(Component.CENTER_ALIGNMENT);

    fileChosenLabel = new JLabel("File Chosen: (filepath)");
    fileChosenLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    visualizeButton = new JButton("Visualize!");
    visualizeButton.setOpaque(true);
    visualizeButton.setFocusPainted(false);
    visualizeButton.setEnabled(false);
    visualizeButton.addActionListener(e -> {
      this.loadFromCsvController.execute(this.selectedFilePath);
    });
    visualizeButton.setAlignmentX(Component.CENTER_ALIGNMENT);

    centrePanel.add(chooseFileButton);
    centrePanel.add(fileChosenLabel);
    centrePanel.add(visualizeButton);

    this.add(centrePanel);
    this.setPreferredSize(new Dimension(300, 200));
  }

  private void chooseFile(ActionEvent e) {
    JFileChooser chooser = new JFileChooser();
    int result = chooser.showOpenDialog(this);

    if (result == JFileChooser.APPROVE_OPTION) {
      this.selectedFilePath = chooser.getSelectedFile().getPath();
      fileChosenLabel.setText("File Chosen: " + this.spliceFilePath(this.selectedFilePath));
      this.visualizeButton.setEnabled(true);
    }
  }

  private String spliceFilePath(String filePath) {
    StringBuilder splicer = new StringBuilder();
    for (int index = filePath.length() - 1; index >= 0; index--) {
      if (filePath.charAt(index) == '/') {
        break;
      }

      splicer.insert(0, filePath.charAt(index));
    }
    return splicer.toString();
  }

  @Override
  public void stateChanged() {}

  @Override
  public void actionPerformed(ActionEvent e) {
    System.out.println("Functionality not implemented yet!");
  }

  public void setLoadFromCsvController(LoadFromCsvController controller) {
    this.loadFromCsvController = controller;
  }
}
