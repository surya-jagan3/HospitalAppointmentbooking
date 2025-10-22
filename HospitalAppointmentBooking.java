import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Patient class
class Patient {
    private String name;
    private int age;
    private String dateOfBirth;
    private String gender;
    private String address;
    private String doctorName;
    private String slot;
    private String reason;

    public Patient(String name, int age, String dateOfBirth, String gender, String address,
                   String doctorName, String slot, String reason) {
        this.name = name;
        this.age = age;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.doctorName = doctorName;
        this.slot = slot;
        this.reason = reason;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
    public String getDoctorName() { return doctorName; }
    public String getSlot() { return slot; }
    public String getReason() { return reason; }
}

// Manages patient data (static for simple demo)
class HospitalManager {
    private static final List<Patient> patients = new ArrayList<>();

    public static void addPatient(Patient patient) {
        patients.add(patient);
    }

    public static List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public static List<Patient> getPatientsForDoctor(String doctorName) {
        return patients.stream()
                .filter(p -> p.getDoctorName().equalsIgnoreCase(doctorName))
                .collect(Collectors.toList());
    }
}

// Main class (single file, one public main)
public class HospitalAppointmentBooking extends JFrame {
    private static final String[] DOCTORS = {"Dr Mike", "Dr Priya", "Dr Tejaswini", "Dr Vishnu", "Dr Sai", "Dr Revathi"};
    private static final String[] GENDERS = {"Male", "Female", "Other"};
    private static final String[] SLOTS = {"Morning (10am-1pm)", "Evening (2pm-5pm)"};

    private static final Map<String, String> DOCTOR_CREDENTIALS = new HashMap<>();
    static {
        DOCTOR_CREDENTIALS.put("mike", "Dr Mike");
        DOCTOR_CREDENTIALS.put("revathi", "Dr Revathi");
        DOCTOR_CREDENTIALS.put("priya", "Dr Priya");
        DOCTOR_CREDENTIALS.put("tejaswini", "Dr Tejaswini");
        DOCTOR_CREDENTIALS.put("vishnu", "Dr Vishnu");
        DOCTOR_CREDENTIALS.put("sai", "Dr Sai");
    }

    private static final String DOCTOR_PASSWORD = "1234";
    private static final String PATIENT_USERNAME = "sr2898";
    private static final String PATIENT_PASSWORD = "5678";

    public HospitalAppointmentBooking() {
        setTitle("Hospital Appointment Booking System");
        setSize(560, 350); // Main window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(235, 243, 255));

        JButton userLoginBtn = new JButton("User Login");
        userLoginBtn.setFont(new Font("Arial", Font.BOLD, 18));
        userLoginBtn.setPreferredSize(new Dimension(160, 45));
        userLoginBtn.addActionListener(e -> showUserSelection());
        panel.add(userLoginBtn);

        add(panel);
        setVisible(true);
    }

    private void showUserSelection() {
        JDialog userDialog = new JDialog(this, "Select User Type", true);
        userDialog.setSize(300, 150);
        userDialog.setLocationRelativeTo(this);

        JPanel selectionPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        JButton patientBtn = new JButton("Patient Login");
        JButton doctorBtn = new JButton("Doctor Login");

        patientBtn.addActionListener(e -> {
            userDialog.dispose();
            showPatientLogin();
        });
        doctorBtn.addActionListener(e -> {
            userDialog.dispose();
            showDoctorLogin();
        });

        selectionPanel.add(patientBtn);
        selectionPanel.add(doctorBtn);
        userDialog.add(selectionPanel);
        userDialog.setVisible(true);
    }

    private void showPatientLogin() {
        JDialog loginDialog = new JDialog(this, "Patient Login", true);
        loginDialog.setSize(300, 150);
        loginDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Username:"));
        panel.add(username);
        panel.add(new JLabel("Password:"));
        panel.add(password);
        panel.add(loginBtn);
        panel.add(cancelBtn);

        loginBtn.addActionListener(e -> {
            if (PATIENT_USERNAME.equals(username.getText()) &&
                    PATIENT_PASSWORD.equals(new String(password.getPassword()))) {
                loginDialog.dispose();
                showPatientInterface();
            } else {
                JOptionPane.showMessageDialog(loginDialog, "Invalid credentials!");
            }
        });

        cancelBtn.addActionListener(e -> loginDialog.dispose());
        loginDialog.add(panel);
        loginDialog.setVisible(true);
    }

    private void showDoctorLogin() {
        JDialog loginDialog = new JDialog(this, "Doctor Login", true);
        loginDialog.setSize(300, 150);
        loginDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Username:"));
        panel.add(username);
        panel.add(new JLabel("Password:"));
        panel.add(password);
        panel.add(loginBtn);
        panel.add(cancelBtn);

        loginBtn.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());
            if (DOCTOR_CREDENTIALS.containsKey(user) && DOCTOR_PASSWORD.equals(pass)) {
                loginDialog.dispose();
                showDoctorInterface(DOCTOR_CREDENTIALS.get(user));
            } else {
                JOptionPane.showMessageDialog(loginDialog, "Invalid credentials!");
            }
        });

        cancelBtn.addActionListener(e -> loginDialog.dispose());
        loginDialog.add(panel);
        loginDialog.setVisible(true);
    }

    private void showPatientInterface() {
        JFrame frame = new JFrame("Patient Appointment Booking");
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(this);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(11, 2, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField dob = new JTextField();
        JComboBox<String> gender = new JComboBox<>(GENDERS);
        JTextArea address = new JTextArea();
        JComboBox<String> doctor = new JComboBox<>(DOCTORS);
        JComboBox<String> slot = new JComboBox<>(SLOTS);
        JTextArea reason = new JTextArea();
        JButton book = new JButton("Book Appointment");

        form.add(new JLabel("Name:")); form.add(name);
        form.add(new JLabel("Age:")); form.add(age);
        form.add(new JLabel("DOB:")); form.add(dob);
        form.add(new JLabel("Gender:")); form.add(gender);
        form.add(new JLabel("Address:")); form.add(new JScrollPane(address));
        form.add(new JLabel("Doctor:")); form.add(doctor);
        form.add(new JLabel("Slot:")); form.add(slot);
        form.add(new JLabel("Reason:")); form.add(new JScrollPane(reason));
        form.add(new JLabel()); form.add(book);

        // Enhanced validation for input fields
        book.addActionListener(e -> {
            try {
                if (name.getText().trim().isEmpty() ||
                        age.getText().trim().isEmpty() ||
                        dob.getText().trim().isEmpty() ||
                        address.getText().trim().isEmpty() ||
                        reason.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }
                int ageValue = Integer.parseInt(age.getText().trim());
                Patient p = new Patient(
                        name.getText().trim(),
                        ageValue,
                        dob.getText().trim(),
                        (String) gender.getSelectedItem(),
                        address.getText().trim(),
                        (String) doctor.getSelectedItem(),
                        (String) slot.getSelectedItem(),
                        reason.getText().trim()
                );
                HospitalManager.addPatient(p);
                JOptionPane.showMessageDialog(frame, "Appointment booked successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Age must be a number!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        frame.add(form);
        frame.setVisible(true);
    }

    private void showDoctorInterface(String doctorName) {
        JFrame frame = new JFrame("Appointments for " + doctorName);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(this);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        List<Patient> doctorPatients = HospitalManager.getPatientsForDoctor(doctorName);

        String[] columns = {"Name", "Age", "DOB", "Gender", "Address", "Slot", "Reason"};
        Object[][] data = new Object[doctorPatients.size()][columns.length];

        for (int i = 0; i < doctorPatients.size(); i++) {
            Patient p = doctorPatients.get(i);
            data[i] = new Object[]{p.getName(), p.getAge(), p.getDateOfBirth(),
                    p.getGender(), p.getAddress(), p.getSlot(), p.getReason()};
        }

        JTable table = new JTable(new DefaultTableModel(data, columns));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalAppointmentBooking::new);
    }
}
