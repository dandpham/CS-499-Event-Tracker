package com.zybooks.eventplanning_danpham;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/**
 * ReportsViewModel loads the maintenance report, turns it into text for the
 * reports screen, and verifies the audit log's hash chain.
 */
public class ReportsViewModel extends ViewModel {

    private final TaskRepository repository;

    // Data the screen observes
    private final MutableLiveData<String> reportText = new MutableLiveData<>();
    private final MutableLiveData<String> verifyMessage = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    /** @param repository where the report and audit log come from */
    public ReportsViewModel(TaskRepository repository) {
        this.repository = repository;
    }

    /** The formatted report for the screen */
    public LiveData<String> getReportText() {
        return reportText;
    }

    /** The result of the last audit log check */
    public LiveData<String> getVerifyMessage() {
        return verifyMessage;
    }

    /** A problem to show the user */
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    /** Call after showing an error, so it isn't shown again */
    public void clearError() {
        errorMessage.setValue(null);
    }

    /** Load the report for the user's aircraft */
    public void loadReport(int userId) {
        repository.getReport(userId, new RepositoryCallback<MaintenanceReport>() {
            // Runs on the main thread after the report loads
            @Override
            public void onSuccess(MaintenanceReport result) {
                reportText.setValue(formatReport(result));
            }

            // Runs on the main thread if that fails
            @Override
            public void onError(Exception e) {
                errorMessage.setValue("Couldn't load report");
            }
        });
    }

    /** Check every audit log entry's hash */
    public void verifyAuditLog() {
        repository.verifyAuditLog(new RepositoryCallback<AuditChain.Result>() {
            // Runs on the main thread after the audit log check finishes
            @Override
            public void onSuccess(AuditChain.Result result) {
                verifyMessage.setValue(result.getMessage());
            }

            // Runs on the main thread if that fails
            @Override
            public void onError(Exception e) {
                errorMessage.setValue("Couldn't verify audit log");
            }
        });
    }

    /**
     * Turn the report into the text the screen shows
     */
    static String formatReport(MaintenanceReport report) {
        StringBuilder text = new StringBuilder();

        text.append("OVERDUE TASKS\n");
        if (report.getOverdueTasks().isEmpty()) {
            text.append("No overdue tasks\n");
        }
        for (MaintenanceTask task : report.getOverdueTasks()) {
            text.append(task.getTailNumber()).append(": ").append(task.getTaskName())
                    .append(" (due ").append(task.getDueDate()).append(' ')
                    .append(task.getDueTime()).append(")\n");
        }

        text.append("\nOVERDUE BY AIRCRAFT\n");
        if (report.getOverdueByAircraft().isEmpty()) {
            text.append("No overdue tasks\n");
        }
        for (MaintenanceReport.CountRow row : report.getOverdueByAircraft()) {
            text.append(row.getLabel()).append(": ").append(row.getCount()).append(" overdue\n");
        }

        text.append("\nMOST FREQUENT REPAIRS\n");
        if (report.getFrequentRepairs().isEmpty()) {
            text.append("No repairs recorded\n");
        }
        for (MaintenanceReport.CountRow row : report.getFrequentRepairs()) {
            text.append(row.getLabel()).append(": ").append(row.getCount())
                    .append(row.getCount() == 1 ? " time\n" : " times\n");
        }

        text.append("\nTASKS BY AIRCRAFT\n");
        if (report.getStatusByAircraft().isEmpty()) {
            text.append("No aircraft yet\n");
        }
        for (MaintenanceReport.StatusRow row : report.getStatusByAircraft()) {
            text.append(row.getTailNumber()).append(": ")
                    .append(row.getOpenCount()).append(" open, ")
                    .append(row.getCompleteCount()).append(" complete\n");
        }

        return text.toString().trim();
    }
}
