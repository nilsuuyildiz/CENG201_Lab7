/*
Nilsu Yıldız
240444020
30.11.2026
 */
package exercise2;
public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node temp = current.next;

            while (temp != null) {
                if (temp.data.grade < minNode.data.grade) {
                    minNode = temp;
                }
                temp = temp.next;
            }

            if (minNode != current) {
                Student tempStudent = current.data;
                current.data = minNode.data;
                minNode.data = tempStudent;
            }

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}
