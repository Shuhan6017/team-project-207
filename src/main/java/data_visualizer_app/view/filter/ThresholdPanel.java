package data_visualizer_app.view.filter;

import data_visualizer_app.interface_adapter.filter.FilterController;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** The inputs for the threshold filter: a comparison and a value. */
public class ThresholdPanel implements OperationPanel {
  private static final int VALUE_FIELD_COLUMNS = 8;

  private final FilterController controller;
  private final JPanel panel = new JPanel();
  private final JComboBox<String> operatorBox;
  private final JTextField valueField = new JTextField(VALUE_FIELD_COLUMNS);

  /** Creates the panel with the comparisons the user can choose from. */
  public ThresholdPanel(FilterController controller, List<String> operators) {
    this.controller = controller;
    this.operatorBox = new JComboBox<>(operators.toArray(new String[0]));
    operatorBox.setName("operator");
    valueField.setName("value");

    panel.add(new JLabel("Keep values"));
    panel.add(operatorBox);
    panel.add(valueField);
  }

  @Override
  public String getOperationName() {
    return "Threshold filter";
  }

  @Override
  public JComponent getComponent() {
    return panel;
  }

  @Override
  public void apply(String column) {
    controller.filter(column, (String) operatorBox.getSelectedItem(), valueField.getText());
  }
}
