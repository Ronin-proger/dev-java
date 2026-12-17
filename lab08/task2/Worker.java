public class Worker {

    private static final int TASK_COUNT = 100;
    private static final int FAILED_TASK = 33;

    private OnTaskDoneListener doneListener;
    private OnTaskErrorListener errorListener;

    public Worker(OnTaskDoneListener doneListener, OnTaskErrorListener errorListener) {
        this.doneListener = doneListener;
        this.errorListener = errorListener;
    }

    public void start() {
        for (int i = 1; i <= TASK_COUNT; i++) {
            if (i == FAILED_TASK) {
                errorListener.onError("Task " + i + " is not done");
            } else {
                doneListener.onDone("Task " + i + " is done");
            }
        }
    }
}
