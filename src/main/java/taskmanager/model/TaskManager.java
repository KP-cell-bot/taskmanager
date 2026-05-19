package taskmanager.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.time.LocalDate;

public class TaskManager {

    private final ObservableList<Task> tasks = FXCollections.observableArrayList();
    private static final String FILE_PATH = "tasks.json";

    // --- CRUD ---

    public void addTask(Task task) {
        tasks.add(task);
        saveToFile();
    }

    public void deleteTask(Task task) {
        tasks.remove(task);
        saveToFile();
    }

    public void updateTask(Task task) {
        // Task is edited in place; just persist
        saveToFile();
    }

    public ObservableList<Task> getTasks() {
        return tasks;
    }

    // --- Persistence ---

    public void saveToFile() {
        JSONArray arr = new JSONArray();

        for (Task t : tasks) {
            JSONObject obj = new JSONObject();
            obj.put("title",       t.getTitle());
            obj.put("description", t.getDescription());
            obj.put("priority",    t.getPriority().name());
            obj.put("status",      t.getStatus().name());
            obj.put("deadline",    t.getDeadline() != null ? t.getDeadline().toString() : "");

            JSONArray tagsArr = new JSONArray();
            for (Tag tag : t.getTags()) {
                tagsArr.put(tag.getName());
            }
            obj.put("tags", tagsArr);

            arr.put(obj);
        }

        try (FileWriter fw = new FileWriter(FILE_PATH)) {
            fw.write(arr.toString(2));
        } catch (IOException e) {
            System.err.println("Could not save tasks: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File f = new File(FILE_PATH);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);

            JSONArray arr = new JSONArray(sb.toString());
            tasks.clear();

            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);

                String deadlineStr = obj.optString("deadline", "");
                LocalDate deadline = deadlineStr.isEmpty() ? LocalDate.now() : LocalDate.parse(deadlineStr);

                Task t = new Task(
                        obj.getString("title"),
                        obj.optString("description", ""),
                        Priority.valueOf(obj.getString("priority")),
                        Status.valueOf(obj.getString("status")),
                        deadline
                );

                JSONArray tagsArr = obj.optJSONArray("tags");
                if (tagsArr != null) {
                    for (int j = 0; j < tagsArr.length(); j++) {
                        t.addTag(new Tag(tagsArr.getString(j)));
                    }
                }

                tasks.add(t);
            }

        } catch (Exception e) {
            System.err.println("Could not load tasks: " + e.getMessage());
        }
    }
}
