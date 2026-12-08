package data_visualizer_app;

import static org.junit.jupiter.api.Assertions.*;

import data_visualizer_app.interface_adapter.export.SaveDataController;
import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvController;
import data_visualizer_app.use_case.export.ExportData;
import data_visualizer_app.use_case.export.ExportDataFetcher;
import data_visualizer_app.use_case.export.ExportType;
import data_visualizer_app.view.DataToVisualizationView;
import data_visualizer_app.view.LoadFromCsvView;

import java.awt.Component;
import java.awt.Container;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * End-to-End test simulating a real user: Import CSV -> Compile Chart -> Filter Data -> Export.
 */
public class EndToEndTest {

    private JFrame mainFrame;

    @BeforeEach
    public void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            mainFrame = new AppBuilder()
                    .addLoadFromCsvView()
                    .addLoadFromCsvUseCase()
                    .addDataToVisualizationView()
                    .addDataToVisualizationUseCase()
                    .addExportUseCase()
                    .addRoomUseCase()
                    .addFilterView()
                    .build();
            mainFrame.setVisible(true);
        });
    }

    @Test
    public void testFullUserFlow() throws Exception {
        assertTrue(mainFrame.isVisible(), "Main window should be visible.");

        SwingUtilities.invokeAndWait(() -> {
            try {
                LoadFromCsvView csvView = findComponent(mainFrame, LoadFromCsvView.class);
                Field controllerField = LoadFromCsvView.class
                        .getDeclaredField("loadFromCsvController");
                controllerField.setAccessible(true);
                LoadFromCsvController controller = (LoadFromCsvController) controllerField
                        .get(csvView);

                java.net.URL resource = getClass().getClassLoader().getResource("fake_data.csv");
                assertNotNull(resource, "fake_data.csv must be in resources");
                File testCsv = new File(resource.toURI());
                controller.execute(testCsv.getAbsolutePath());
            } catch (Exception e) {
                fail("Failed to simulate CSV Import: " + e.getMessage());
            }
        });
        Thread.sleep(500);

        SwingUtilities.invokeAndWait(() -> {
            DataToVisualizationView graphView = findComponent(mainFrame,
                    DataToVisualizationView.class);
            JButton compileBtn = findButtonByText(graphView, "Compile");
            compileBtn.doClick();
        });
        Thread.sleep(500);

        SwingUtilities.invokeAndWait(() -> {
            DataToVisualizationView graphView = findComponent(mainFrame,
                    DataToVisualizationView.class);
            JButton filterBtn = findButtonByText(graphView, "Filter data");
            filterBtn.doClick();

            data_visualizer_app.view.filter.FilterView filterView =
                    findComponent(mainFrame, data_visualizer_app.view.filter.FilterView.class);
            assertNotNull(filterView, "FilterView should be visible");

            JComboBox<String> operationBox = findComboBoxByName(filterView, "operation");
            operationBox.setSelectedItem("Threshold filter");

            JTextField valueField = findTextFieldByName(filterView, "value");
            if (valueField != null) {
                valueField.setText("2.0");
            }

            JButton applyBtn = findButtonByName(filterView, "apply");
            assertNotNull(applyBtn, "Apply button should be present");
            applyBtn.doClick();
        });
        Thread.sleep(800);

        SwingUtilities.invokeAndWait(() -> {
            data_visualizer_app.view.filter.FilterView filterView =
                    findComponent(mainFrame, data_visualizer_app.view.filter.FilterView.class);
            JButton backBtn = findButtonByName(filterView, "back");
            if (backBtn != null) {
                backBtn.doClick();
            }
        });
        Thread.sleep(500);

        final File tempOutputFile = File.createTempFile("e2e_export_", ".csv");
        tempOutputFile.deleteOnExit();

        SwingUtilities.invokeAndWait(() -> {
            DataToVisualizationView graphView = findComponent(mainFrame,
                    DataToVisualizationView.class);
            try {
                // 反射拿到 Controller
                Field controllerField = DataToVisualizationView.class
                        .getDeclaredField("saveDataController");
                controllerField.setAccessible(true);
                SaveDataController controller = (SaveDataController) controllerField.get(graphView);

                Field fetcherField = DataToVisualizationView.class.getDeclaredField("dataFetcher");
                fetcherField.setAccessible(true);
                ExportDataFetcher fetcher = (ExportDataFetcher) fetcherField.get(graphView);
                ExportData data = fetcher.getLatestExportData();

                assertNotNull(data, "Exported data should not be null");

                controller.execute(data, tempOutputFile.getAbsolutePath(),
                        null, ExportType.CSV_DATA);

            } catch (Exception e) {
                fail("Failed to execute export: " + e.getMessage());
            }
        });

        Thread.sleep(200);

        assertTrue(tempOutputFile.exists(), "Exported file should exist");
        assertTrue(tempOutputFile.length() > 0, "Exported file should contain data");

        List<String> lines = Files.readAllLines(tempOutputFile.toPath(), StandardCharsets.UTF_8);

        assertEquals("force_N,extension_cm", lines.get(0), "The header row should be correct");

        assertEquals(11, lines.size(),
                "Exported data should contain 10 rows of data plus 1 header");

        assertEquals("0.49,2.1", lines.get(1),
                "The first data row should match the expected CSV row");

        assertEquals("4.91,19.4", lines.get(lines.size() - 1),
                "The last data row should match the expected CSV row");
    }

    private <T extends Component> T findComponent(Container root, Class<T> clazz) {
        for (Component c : root.getComponents()) {
            if (clazz.isInstance(c)) return clazz.cast(c);
            if (c instanceof Container) {
                T found = findComponent((Container) c, clazz);
                if (found != null) return found;
            }
        }
        return null;
    }

    private JButton findButtonByText(Container root, String text) {
        List<JButton> buttons = new ArrayList<>();
        collectButtons(root, buttons);
        for (JButton btn : buttons) {
            if (text.equals(btn.getText())) return btn;
        }
        return null;
    }

    private void collectButtons(Container root, List<JButton> list) {
        for (Component c : root.getComponents()) {
            if (c instanceof JButton) list.add((JButton) c);
            if (c instanceof Container) collectButtons((Container) c, list);
        }
    }

    private JComboBox<String> findComboBoxByName(Container root, String name) {
        for (Component c : root.getComponents()) {
            if (c instanceof JComboBox && name.equals(c.getName())) return (JComboBox<String>) c;
            if (c instanceof Container) {
                JComboBox<String> found = findComboBoxByName((Container) c, name);
                if (found != null) return found;
            }
        }
        return null;
    }

    private JTextField findTextFieldByName(Container root, String name) {
        for (Component c : root.getComponents()) {
            if (c instanceof JTextField && name.equals(c.getName())) return (JTextField) c;
            if (c instanceof Container) {
                JTextField found = findTextFieldByName((Container) c, name);
                if (found != null) return found;
            }
        }
        return null;
    }

    private JButton findButtonByName(Container root, String name) {
        for (Component c : root.getComponents()) {
            if (c instanceof JButton && name.equals(c.getName())) return (JButton) c;
            if (c instanceof Container) {
                JButton found = findButtonByName((Container) c, name);
                if (found != null) return found;
            }
        }
        return null;
    }
}