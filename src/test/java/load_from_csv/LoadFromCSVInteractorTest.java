package load_from_csv;

import data_visualizer_app.entity.WorkingSet;
import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvOutputBoundary;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvDataAccessInterface;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvInputBoundary;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvInputData;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvInteractor;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvOutputData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LoadFromCSVInteractorTest
{
    private WorkingSet savedWorkingSet;
    private final LoadFromCsvDataAccessInterface testDataAccessObject = workingSet -> savedWorkingSet = workingSet;

    @Test
    void successTest()
    {
        LoadFromCsvInputData filePathPayload = new LoadFromCsvInputData("src/main/resources/fake_data.csv");
        LoadFromCsvOutputBoundary testPresenter = new LoadFromCsvOutputBoundary()
        {
            @Override
            public void prepareSuccessView(LoadFromCsvOutputData csvContentPayload)
            {
                Assertions.assertEquals(List.of("force_N", "extension_cm"), csvContentPayload.getColumnNames());
                Assertions.assertTrue(csvContentPayload.getRowCount() > 0);
            }

            @Override
            public void prepareFailView(String msg)
            {
                Assertions.fail("Use case failure is unexpected.");
            }
        };

        LoadFromCsvInputBoundary interactor = new LoadFromCsvInteractor(testDataAccessObject, testPresenter);
        interactor.execute(filePathPayload);

        Assertions.assertNotNull(savedWorkingSet, "The loaded data should be saved.");
        Assertions.assertEquals(List.of(0.49, 2.1), savedWorkingSet.getData().getRows().get(0));
    }

    @Test
    void notCSVFailTest()
    {
        LoadFromCsvInputData filePathPayload = new LoadFromCsvInputData("data.txt");
        LoadFromCsvOutputBoundary testPresenter = new LoadFromCsvOutputBoundary()
        {
            @Override
            public void prepareSuccessView(LoadFromCsvOutputData csvContentPayload)
            {
                Assertions.fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String msg)
            {
                Assertions.assertEquals("File is not of type .csv.", msg);
            }
        };

        LoadFromCsvInputBoundary interactor = new LoadFromCsvInteractor(testDataAccessObject, testPresenter);
        interactor.execute(filePathPayload);

        Assertions.assertNull(savedWorkingSet, "Nothing should be saved after a failure.");
    }

    @Test
    void missingFileFailTest()
    {
        LoadFromCsvInputData filePathPayload = new LoadFromCsvInputData("does_not_exist.csv");
        LoadFromCsvOutputBoundary testPresenter = new LoadFromCsvOutputBoundary()
        {
            @Override
            public void prepareSuccessView(LoadFromCsvOutputData csvContentPayload)
            {
                Assertions.fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String msg)
            {
                Assertions.assertEquals("Failed to load contents from .csv.", msg);
            }
        };

        LoadFromCsvInputBoundary interactor = new LoadFromCsvInteractor(testDataAccessObject, testPresenter);
        interactor.execute(filePathPayload);

        Assertions.assertNull(savedWorkingSet, "Nothing should be saved after a failure.");
    }
}
