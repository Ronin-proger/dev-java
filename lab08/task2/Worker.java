public class Worker {

    private OnTaskDoneListener doneListener;
    private OnTaskErrorListener errorListener;

    public Worker(OnTaskDoneListener doneListener, OnTaskErrorListener errorListener) {
        this.doneListener = doneListener;
        this.errorListener = errorListener;
    }

    public void start() {
        for (int i = 1; i <= 100; i++) {
            if (i == 33) {
                errorListener.onError("Task " + i + " is not done");
            } else {
                doneListener.onDone("Task " + i + " is done");
            }
        }
    }
}
