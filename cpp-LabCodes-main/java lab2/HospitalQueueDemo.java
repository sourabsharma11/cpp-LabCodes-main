import java.util.Comparator;
import java.util.PriorityQueue;

class Patient {
    private int patientId;
    private String name;
    private int priorityLevel;
    private int arrivalOrder;

    public Patient(int patientId, String name, int priorityLevel, int arrivalOrder) {
        this.patientId = patientId;
        this.name = name;
        this.priorityLevel = priorityLevel;
        this.arrivalOrder = arrivalOrder;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public int getArrivalOrder() {
        return arrivalOrder;
    }

    @Override
    public String toString() {
        return name + " - Priority " + priorityLevel;
    }
}

public class HospitalQueueDemo {
    public static void main(String[] args) {
        Comparator<Patient> patientComparator = (p1, p2) -> {
            if (p1.getPriorityLevel() != p2.getPriorityLevel()) {
                return Integer.compare(p1.getPriorityLevel(), p2.getPriorityLevel());
            }
            return Integer.compare(p1.getArrivalOrder(), p2.getArrivalOrder());
        };

        PriorityQueue<Patient> queue = new PriorityQueue<>(patientComparator);
        int sequence = 0;

        queue.add(new Patient(1, "Patient A", 1, ++sequence));
        queue.add(new Patient(2, "Patient B", 2, ++sequence));
        queue.add(new Patient(3, "Patient C", 1, ++sequence));
        queue.add(new Patient(4, "Patient D", 3, ++sequence));

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
