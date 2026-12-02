/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import controller.DashboardController;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.Timer;
import java.sql.ResultSet;
import javax.swing.JLabel;
import java.awt.Color;
/**
 *
 * @author Asus
 */
public class Dashboard extends javax.swing.JFrame {
    private DashboardController controller;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Dashboard.class.getName());

    /**
     * Creates new form Dashboard
     */
public Dashboard() {
    initComponents();
    controller = new DashboardController();
    
    loadDashboard();
    tampilTanggal();
    tampilJam();
    tampilDeadline();
    panelMatkul.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    panelTugas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }
    private void loadDashboard() {
        lblangkaMatkul.setText(String.valueOf(controller.getTotalMatkul()));
        lblAngkaTugas.setText(String.valueOf(controller.getTotalTugas()));
    }
    private void tampilTanggal() {

        LocalDate sekarang = LocalDate.now();

        DateTimeFormatter format = DateTimeFormatter.ofPattern(
                "EEEE, dd MMMM yyyy",
                new Locale("id", "ID")
        );

        lblTanggal.setText(sekarang.format(format));
    }
    private void tampilJam() {

        Timer timer = new Timer(1000, e -> {

            LocalTime sekarang = LocalTime.now();

            DateTimeFormatter format =
                    DateTimeFormatter.ofPattern("HH:mm:ss");

            lblJam.setText(sekarang.format(format));

        });

        timer.start();
    }
    private void tampilDeadline() {

        JLabel[] judul = {
            lblJudul1,
            lblJudul2,
            lblJudul3,
            lblJudul4
        };

        JLabel[] deadline = {
            lblDeadline1,
            lblDeadline2,
            lblDeadline3,
            lblDeadline4
        };

        JLabel[] status = {
            lblStatus1,
            lblStatus2,
            lblStatus3,
            lblStatus4
        };

        JLabel[] titik = {
            lblPrioritas1,
            lblPrioritas2,
            lblPrioritas3,
            lblPrioritas4
        };

        // Kosongkan dulu semua slot, supaya data contoh (dummy) dari form editor
        // tidak pernah tersisa saat data asli lebih sedikit dari 4.
        for (int k = 0; k < judul.length; k++) {
            judul[k].setText("-");
            deadline[k].setText("");
            status[k].setText("");
            status[k].setOpaque(false);
            titik[k].setForeground(new Color(156, 163, 175));
        }

        try {

            ResultSet rs = controller.getDeadlineTerdekat();

            DateTimeFormatter formatTgl = DateTimeFormatter.ofPattern(
                    "dd MMMM yyyy", new Locale("id", "ID"));

            int i = 0;

            while (rs != null && rs.next() && i < judul.length) {

                judul[i].setText(rs.getString("judul"));

                java.sql.Date tglDeadline = rs.getDate("deadline");
                if (tglDeadline != null) {
                    deadline[i].setText(tglDeadline.toLocalDate().format(formatTgl));
                }

                String s = rs.getString("status");
                status[i].setText(s);
                status[i].setOpaque(true);

                switch (s) {

                    case "Belum":
                        status[i].setForeground(new Color(185, 28, 28));
                        status[i].setBackground(new Color(254, 226, 226));
                        break;

                    case "Proses":
                        status[i].setForeground(new Color(194, 65, 12));
                        status[i].setBackground(new Color(255, 237, 213));
                        break;

                    case "Selesai":
                        status[i].setForeground(new Color(22, 163, 74));
                        status[i].setBackground(new Color(220, 252, 231));
                        break;

                    default:
                        status[i].setForeground(new Color(55, 65, 81));
                        status[i].setBackground(new Color(229, 231, 235));
                }

                String prioritas = rs.getString("prioritas");
                if (prioritas != null) {
                    switch (prioritas) {
                        case "Tinggi":
                            titik[i].setForeground(new Color(239, 68, 68));
                            break;
                        case "Sedang":
                            titik[i].setForeground(new Color(245, 158, 11));
                            break;
                        case "Rendah":
                            titik[i].setForeground(new Color(34, 197, 94));
                            break;
                    }
                }

                i++;
            }

            if (i == 0) {
                lblJudul1.setText("Tidak ada tugas");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        panelMatkul = new javax.swing.JPanel();
        lblMatkul = new javax.swing.JLabel();
        lblKelolaMatkul = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        panelTugas = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lbltugas = new javax.swing.JLabel();
        lblKelolaTugas = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        panelDeadline = new javax.swing.JPanel();
        btDaftarTugas = new javax.swing.JButton();
        lblDeadline = new javax.swing.JLabel();
        lblPrioritas1 = new javax.swing.JLabel();
        lblJudul1 = new javax.swing.JLabel();
        lblDeadline1 = new javax.swing.JLabel();
        lblStatus1 = new javax.swing.JLabel();
        lblPrioritas2 = new javax.swing.JLabel();
        lblJudul2 = new javax.swing.JLabel();
        lblDeadline2 = new javax.swing.JLabel();
        lblStatus2 = new javax.swing.JLabel();
        lblDeadline3 = new javax.swing.JLabel();
        lblPrioritas3 = new javax.swing.JLabel();
        lblJudul3 = new javax.swing.JLabel();
        lblStatus3 = new javax.swing.JLabel();
        lblJudul4 = new javax.swing.JLabel();
        lblPrioritas4 = new javax.swing.JLabel();
        lblStatus4 = new javax.swing.JLabel();
        lblDeadline4 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        panelTanggal = new javax.swing.JPanel();
        lblIconTgl = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        lblJam = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblTotalMatkul = new javax.swing.JLabel();
        lblangkaMatkul = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTotalTugas = new javax.swing.JLabel();
        lblAngkaTugas = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard");
        setBackground(new java.awt.Color(0, 102, 102));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(17, 24, 39));
        jLabel1.setText("TO-DO LIST MAHASISWA");

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lblSub.setForeground(new java.awt.Color(107, 114, 128));
        lblSub.setText("Kelola Tugas Kuliahmu Dengan Mudah");

        lblWelcome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/hand.png"))); // NOI18N

        panelMatkul.setBackground(new java.awt.Color(16, 185, 129));
        panelMatkul.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 204, 255)));
        panelMatkul.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelMatkulMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panelMatkulMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panelMatkulMouseExited(evt);
            }
        });

        lblMatkul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMatkul.setForeground(new java.awt.Color(255, 255, 255));
        lblMatkul.setText("MATA KULIAH");

        lblKelolaMatkul.setForeground(new java.awt.Color(255, 255, 255));
        lblKelolaMatkul.setText("Lihat Dan Kelola Data Mata Kuliah");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/book.png"))); // NOI18N

        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Klik untuk membuka  >");

        javax.swing.GroupLayout panelMatkulLayout = new javax.swing.GroupLayout(panelMatkul);
        panelMatkul.setLayout(panelMatkulLayout);
        panelMatkulLayout.setHorizontalGroup(
            panelMatkulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMatkulLayout.createSequentialGroup()
                .addGroup(panelMatkulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMatkulLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(lblMatkul))
                    .addGroup(panelMatkulLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblKelolaMatkul))
                    .addGroup(panelMatkulLayout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jLabel16)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        panelMatkulLayout.setVerticalGroup(
            panelMatkulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMatkulLayout.createSequentialGroup()
                .addGroup(panelMatkulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMatkulLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelMatkulLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKelolaMatkul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel16)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelTugas.setBackground(new java.awt.Color(14, 165, 233));
        panelTugas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 255)));
        panelTugas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panelTugasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panelTugasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panelTugasMouseExited(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/task.png"))); // NOI18N

        lbltugas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbltugas.setForeground(new java.awt.Color(255, 255, 255));
        lbltugas.setText("TUGAS");

        lblKelolaTugas.setForeground(new java.awt.Color(255, 255, 255));
        lblKelolaTugas.setText("Lihat Dan Kelola Tugas Kuliah");

        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Klik untuk membuka  >");

        javax.swing.GroupLayout panelTugasLayout = new javax.swing.GroupLayout(panelTugas);
        panelTugas.setLayout(panelTugasLayout);
        panelTugasLayout.setHorizontalGroup(
            panelTugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTugasLayout.createSequentialGroup()
                .addGroup(panelTugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTugasLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(lbltugas, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelTugasLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(lblKelolaTugas))
                    .addGroup(panelTugasLayout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jLabel17)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        panelTugasLayout.setVerticalGroup(
            panelTugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTugasLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelTugasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbltugas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblKelolaTugas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        panelDeadline.setBackground(new java.awt.Color(255, 255, 255));
        panelDeadline.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 102, 102)));

        btDaftarTugas.setText("Lihat Semua Tugas            >");
        btDaftarTugas.addActionListener(this::btDaftarTugasActionPerformed);

        lblDeadline.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblDeadline.setForeground(new java.awt.Color(17, 24, 39));
        lblDeadline.setText("Deadline Terdekat");

        lblPrioritas1.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        lblPrioritas1.setForeground(new java.awt.Color(239, 68, 68));
        lblPrioritas1.setText(" ●");

        lblJudul1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJudul1.setForeground(new java.awt.Color(31, 41, 55));
        lblJudul1.setText("Basis Data");

        lblDeadline1.setForeground(new java.awt.Color(102, 102, 102));
        lblDeadline1.setText("12 Juli 2026");

        lblStatus1.setBackground(new java.awt.Color(219, 234, 254));
        lblStatus1.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblStatus1.setForeground(new java.awt.Color(30, 64, 175));
        lblStatus1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus1.setText("Proses");
        lblStatus1.setOpaque(true);

        lblPrioritas2.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        lblPrioritas2.setForeground(new java.awt.Color(245, 158, 11));
        lblPrioritas2.setText(" ●");

        lblJudul2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJudul2.setForeground(new java.awt.Color(31, 41, 55));
        lblJudul2.setText("PBO");

        lblDeadline2.setForeground(new java.awt.Color(102, 102, 102));
        lblDeadline2.setText("12 Juli 2026");

        lblStatus2.setBackground(new java.awt.Color(255, 237, 213));
        lblStatus2.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblStatus2.setForeground(new java.awt.Color(194, 65, 12));
        lblStatus2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus2.setText("Belum ");
        lblStatus2.setOpaque(true);

        lblDeadline3.setForeground(new java.awt.Color(102, 102, 102));
        lblDeadline3.setText("12 Juli 2026");

        lblPrioritas3.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        lblPrioritas3.setForeground(new java.awt.Color(34, 197, 94));
        lblPrioritas3.setText(" ●");

        lblJudul3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJudul3.setForeground(new java.awt.Color(31, 41, 55));
        lblJudul3.setText("MATDIS");

        lblStatus3.setBackground(new java.awt.Color(255, 237, 213));
        lblStatus3.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblStatus3.setForeground(new java.awt.Color(192, 65, 12));
        lblStatus3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus3.setText("Belum");
        lblStatus3.setOpaque(true);

        lblJudul4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblJudul4.setForeground(new java.awt.Color(31, 41, 55));
        lblJudul4.setText("SO");

        lblPrioritas4.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        lblPrioritas4.setForeground(new java.awt.Color(34, 197, 94));
        lblPrioritas4.setText(" ●");

        lblStatus4.setBackground(new java.awt.Color(220, 252, 231));
        lblStatus4.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblStatus4.setForeground(new java.awt.Color(22, 101, 52));
        lblStatus4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus4.setText("Selesai");
        lblStatus4.setOpaque(true);

        lblDeadline4.setForeground(new java.awt.Color(102, 102, 102));
        lblDeadline4.setText("12 Juli 2026");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/time.png"))); // NOI18N

        javax.swing.GroupLayout panelDeadlineLayout = new javax.swing.GroupLayout(panelDeadline);
        panelDeadline.setLayout(panelDeadlineLayout);
        panelDeadlineLayout.setHorizontalGroup(
            panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDeadlineLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDeadline)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDeadlineLayout.createSequentialGroup()
                .addGap(0, 93, Short.MAX_VALUE)
                .addComponent(btDaftarTugas)
                .addGap(83, 83, 83))
            .addGroup(panelDeadlineLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrioritas4)
                            .addComponent(lblPrioritas1)
                            .addComponent(lblPrioritas3, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblJudul4)
                            .addComponent(lblDeadline4)
                            .addComponent(lblDeadline2)
                            .addComponent(lblDeadline3)
                            .addComponent(lblJudul3)
                            .addComponent(lblDeadline1)
                            .addComponent(lblJudul1)))
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addComponent(lblPrioritas2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblJudul2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDeadlineLayout.createSequentialGroup()
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStatus2)
                            .addComponent(lblStatus1))
                        .addGap(47, 47, 47))
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStatus3)
                            .addComponent(lblStatus4))
                        .addContainerGap())))
        );
        panelDeadlineLayout.setVerticalGroup(
            panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDeadlineLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(6, 6, 6))
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addComponent(lblDeadline)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPrioritas1)
                        .addComponent(lblJudul1))
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblStatus1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDeadline1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblJudul3)
                            .addComponent(lblPrioritas3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblDeadline3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPrioritas4)
                            .addComponent(lblJudul4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblDeadline4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelDeadlineLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(panelDeadlineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPrioritas2)
                            .addComponent(lblJudul2)
                            .addComponent(lblStatus2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblDeadline2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addComponent(lblStatus3)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDeadlineLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblStatus4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(btDaftarTugas)
                .addGap(9, 9, 9))
        );

        panelTanggal.setBackground(new java.awt.Color(255, 251, 235));
        panelTanggal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(253, 230, 138)));

        lblIconTgl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/date.png"))); // NOI18N

        lblTanggal.setForeground(new java.awt.Color(180, 83, 9));
        lblTanggal.setText("Jumat, 10 Juli 2026");

        lblJam.setForeground(new java.awt.Color(146, 64, 14));
        lblJam.setText("10.30 WIB");

        javax.swing.GroupLayout panelTanggalLayout = new javax.swing.GroupLayout(panelTanggal);
        panelTanggal.setLayout(panelTanggalLayout);
        panelTanggalLayout.setHorizontalGroup(
            panelTanggalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTanggalLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblIconTgl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelTanggalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTanggal)
                    .addComponent(lblJam))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        panelTanggalLayout.setVerticalGroup(
            panelTanggalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTanggalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTanggalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTanggalLayout.createSequentialGroup()
                        .addComponent(lblIconTgl)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelTanggalLayout.createSequentialGroup()
                        .addComponent(lblTanggal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblJam)))
                .addContainerGap())
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204)));

        lblTotalMatkul.setText("Total Mata Kuliah :");

        lblangkaMatkul.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblangkaMatkul.setForeground(new java.awt.Color(70, 70, 229));
        lblangkaMatkul.setText("0");

        jLabel4.setText("Mata Kuliah Terdaftar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addComponent(lblangkaMatkul)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(lblTotalMatkul))
                .addGap(35, 35, 35))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalMatkul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblangkaMatkul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 204)));

        lblTotalTugas.setText("Total Tugas Kuliah :");

        lblAngkaTugas.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblAngkaTugas.setForeground(new java.awt.Color(16, 185, 129));
        lblAngkaTugas.setText("0");

        jLabel5.setText("Tugas Terdaftar");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(47, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(lblTotalTugas)
                        .addGap(40, 40, 40))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(48, 48, 48))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(lblAngkaTugas)
                        .addGap(82, 82, 82))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalTugas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAngkaTugas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel6.setText("Kelola seluruh aktivitas kuliahmu di sini.");

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/todolist.png"))); // NOI18N

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(55, 65, 81));
        jLabel13.setText("Selamat Datang");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(75, 85, 99));
        jLabel15.setText("Tetap Semangat! Kerjakan Tugas Tepat Waktu Dan Raih Hasil Terbaik.");

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/rocket.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(jLabel6))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(panelMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panelTugas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel15)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 102, Short.MAX_VALUE)
                        .addComponent(panelTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(92, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(303, 303, 303)
                        .addComponent(lblSub)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel13)
                            .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addGap(36, 36, 36))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSub)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelTugas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panelMatkul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel14)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addGap(8, 8, 8))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 44, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btDaftarTugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btDaftarTugasActionPerformed
        FormTugas ft = new FormTugas();
        ft.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btDaftarTugasActionPerformed

    private void panelMatkulMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelMatkulMouseClicked
        FormMataKuliah fm = new FormMataKuliah();
        fm.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_panelMatkulMouseClicked

    private void panelTugasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelTugasMouseClicked
        FormTugas ft = new FormTugas();
        ft.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_panelTugasMouseClicked

    private void panelMatkulMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelMatkulMouseEntered
        panelMatkul.setBackground(new Color(79, 70, 229));
    }//GEN-LAST:event_panelMatkulMouseEntered

    private void panelMatkulMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelMatkulMouseExited
        panelMatkul.setBackground(new Color(16, 185, 129));
    }//GEN-LAST:event_panelMatkulMouseExited

    private void panelTugasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelTugasMouseEntered
        panelTugas.setBackground(new Color(5, 150, 105));
    }//GEN-LAST:event_panelTugasMouseEntered

    private void panelTugasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panelTugasMouseExited
        panelTugas.setBackground(new Color(14, 165, 233));
    }//GEN-LAST:event_panelTugasMouseExited

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btDaftarTugas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblAngkaTugas;
    private javax.swing.JLabel lblDeadline;
    private javax.swing.JLabel lblDeadline1;
    private javax.swing.JLabel lblDeadline2;
    private javax.swing.JLabel lblDeadline3;
    private javax.swing.JLabel lblDeadline4;
    private javax.swing.JLabel lblIconTgl;
    private javax.swing.JLabel lblJam;
    private javax.swing.JLabel lblJudul1;
    private javax.swing.JLabel lblJudul2;
    private javax.swing.JLabel lblJudul3;
    private javax.swing.JLabel lblJudul4;
    private javax.swing.JLabel lblKelolaMatkul;
    private javax.swing.JLabel lblKelolaTugas;
    private javax.swing.JLabel lblMatkul;
    private javax.swing.JLabel lblPrioritas1;
    private javax.swing.JLabel lblPrioritas2;
    private javax.swing.JLabel lblPrioritas3;
    private javax.swing.JLabel lblPrioritas4;
    private javax.swing.JLabel lblStatus1;
    private javax.swing.JLabel lblStatus2;
    private javax.swing.JLabel lblStatus3;
    private javax.swing.JLabel lblStatus4;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTotalMatkul;
    private javax.swing.JLabel lblTotalTugas;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JLabel lblangkaMatkul;
    private javax.swing.JLabel lbltugas;
    private javax.swing.JPanel panelDeadline;
    private javax.swing.JPanel panelMatkul;
    private javax.swing.JPanel panelTanggal;
    private javax.swing.JPanel panelTugas;
    // End of variables declaration//GEN-END:variables
}
