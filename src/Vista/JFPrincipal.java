
package Vista;


public class JFPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFPrincipal.class.getName());

   
    public JFPrincipal() {
        initComponents();
        this.setLocationRelativeTo(null);
        java.awt.Font fuenteNegrita = new java.awt.Font("Arial", java.awt.Font.BOLD, 16);
        JMenuPrincipal.setUI(new javax.swing.plaf.basic.BasicMenuBarUI());
        
        this.JMenuPrincipal.setVisible(false);
        JMenuPrincipal.setOpaque(true);
        JMenuPrincipal.setBackground(new java.awt.Color(0, 170, 228));
        JMenuPrincipal.setBorderPainted(false);
        
        JPerfil.setForeground(java.awt.Color.WHITE);
        JPerfil.setFont(fuenteNegrita);
        JGestion.setForeground(java.awt.Color.WHITE);
        JGestion.setFont(fuenteNegrita);
        JRegistros.setForeground(java.awt.Color.WHITE);
        JRegistros.setFont(fuenteNegrita);
        JReportes.setForeground(java.awt.Color.WHITE);
        JReportes.setFont(fuenteNegrita);
        JSalir.setForeground(java.awt.Color.WHITE);
        JSalir.setFont(fuenteNegrita);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JPanelContenedor = new javax.swing.JPanel();
        JPanelPerfil = new javax.swing.JPanel();
        btnIniciarSesion = new javax.swing.JButton();
        JPVerPerfil = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        JLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblLegajo = new javax.swing.JLabel();
        lblCarrera = new javax.swing.JLabel();
        lblAño = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstMaterias = new javax.swing.JList<>();
        JPInscribirse = new javax.swing.JPanel();
        JPInscribirse2 = new javax.swing.JPanel();
        JLlblInscribirse1 = new javax.swing.JLabel();
        JPInscribirsetxtNombre = new javax.swing.JTextField();
        JLlblInscribirse2 = new javax.swing.JLabel();
        JPInscribirsenudCuatrimestre = new javax.swing.JSpinner();
        JPlblInscribirse3 = new javax.swing.JLabel();
        JPInscribirsetxtCodigo = new javax.swing.JTextField();
        JPlblInscribirse4 = new javax.swing.JLabel();
        JPInscribirsetxtAño = new javax.swing.JTextField();
        JPInscribirsebtnInscribirse = new javax.swing.JButton();
        JPBajaMateria = new javax.swing.JPanel();
        JPBajaMateria2 = new javax.swing.JPanel();
        JPBMsp2 = new javax.swing.JScrollPane();
        JPBMlstMateria = new javax.swing.JList<>();
        JPBMbtnDarBaja = new javax.swing.JButton();
        JPMateriaYPromedio = new javax.swing.JPanel();
        JPBuscarMateria = new javax.swing.JPanel();
        JPRegistroAsistencia = new javax.swing.JPanel();
        JPRegistroNota = new javax.swing.JPanel();
        JPReportes = new javax.swing.JPanel();
        JMenuPrincipal = new javax.swing.JMenuBar();
        JPerfil = new javax.swing.JMenu();
        JMIVerPerfil = new javax.swing.JMenuItem();
        JGestion = new javax.swing.JMenu();
        JMItemMateria = new javax.swing.JMenuItem();
        JMIDarseBaja = new javax.swing.JMenuItem();
        JMIMateriaPromedio = new javax.swing.JMenuItem();
        JMIBuscarMateria = new javax.swing.JMenuItem();
        JRegistros = new javax.swing.JMenu();
        JMIAsistencia = new javax.swing.JMenuItem();
        JMINotas = new javax.swing.JMenuItem();
        JReportes = new javax.swing.JMenu();
        JMIReportes = new javax.swing.JMenuItem();
        JSalir = new javax.swing.JMenu();
        JMISalir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Autogestión - Instancia Evaluativa 2");
        setPreferredSize(new java.awt.Dimension(1024, 680));

        JPanelContenedor.setLayout(new java.awt.CardLayout());

        JPanelPerfil.setBackground(new java.awt.Color(0, 170, 228));

        btnIniciarSesion.setBackground(new java.awt.Color(212, 212, 212));
        btnIniciarSesion.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnIniciarSesion.setText("Iniciar Sesion");
        btnIniciarSesion.addActionListener(this::btnIniciarSesionActionPerformed);

        javax.swing.GroupLayout JPanelPerfilLayout = new javax.swing.GroupLayout(JPanelPerfil);
        JPanelPerfil.setLayout(JPanelPerfilLayout);
        JPanelPerfilLayout.setHorizontalGroup(
            JPanelPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelPerfilLayout.createSequentialGroup()
                .addGap(360, 360, 360)
                .addComponent(btnIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        JPanelPerfilLayout.setVerticalGroup(
            JPanelPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelPerfilLayout.createSequentialGroup()
                .addGap(320, 320, 320)
                .addComponent(btnIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        JPanelContenedor.add(JPanelPerfil, "card4");

        JPVerPerfil.setBackground(new java.awt.Color(255, 255, 255));
        JPVerPerfil.setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        JLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        JLabel7.setText("Datos del estudiante");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel1.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel2.setText("Legajo:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel3.setText("Carrera:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Año de ingreso:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel5.setText("Materias:");

        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblNombre.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        lblNombre.setPreferredSize(new java.awt.Dimension(4, 4));

        lblLegajo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblLegajo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        lblLegajo.setPreferredSize(new java.awt.Dimension(4, 4));

        lblCarrera.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblCarrera.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblAño.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblAño.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        lblAño.setPreferredSize(new java.awt.Dimension(4, 26));

        lstMaterias.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lstMaterias.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(lstMaterias);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(338, 338, 338)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(lblAño, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(JLabel7)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addGap(18, 18, 18)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3))
                            .addGap(18, 18, 18)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                .addComponent(lblLegajo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblCarrera, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap(340, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(JLabel7)
                .addGap(48, 48, 48)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(16, 16, 16))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(lblLegajo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(lblCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblAño, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(250, Short.MAX_VALUE))
        );

        JPVerPerfil.add(jPanel1, "card2");

        JPanelContenedor.add(JPVerPerfil, "card2");

        JPInscribirse.setLayout(new java.awt.CardLayout());

        JPInscribirse2.setBackground(new java.awt.Color(255, 255, 255));

        JLlblInscribirse1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        JLlblInscribirse1.setText("Ingrese el nombre de la materia:");

        JPInscribirsetxtNombre.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        JPInscribirsetxtNombre.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Requerido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 10))); // NOI18N

        JLlblInscribirse2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        JLlblInscribirse2.setText("Ingrese el cuatrimestre:");

        JPInscribirsenudCuatrimestre.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Requerido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 10))); // NOI18N

        JPlblInscribirse3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        JPlblInscribirse3.setText("Ingrese el código de la materia:");

        JPInscribirsetxtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        JPInscribirsetxtCodigo.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Requerido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 10))); // NOI18N

        JPlblInscribirse4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        JPlblInscribirse4.setText("Ingrese el año:");

        JPInscribirsetxtAño.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        JPInscribirsetxtAño.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Requerido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 10))); // NOI18N

        JPInscribirsebtnInscribirse.setBackground(new java.awt.Color(0, 170, 228));
        JPInscribirsebtnInscribirse.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        JPInscribirsebtnInscribirse.setForeground(new java.awt.Color(255, 255, 255));
        JPInscribirsebtnInscribirse.setText("Inscribirse");

        javax.swing.GroupLayout JPInscribirse2Layout = new javax.swing.GroupLayout(JPInscribirse2);
        JPInscribirse2.setLayout(JPInscribirse2Layout);
        JPInscribirse2Layout.setHorizontalGroup(
            JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPInscribirse2Layout.createSequentialGroup()
                .addGap(201, 201, 201)
                .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JPInscribirse2Layout.createSequentialGroup()
                        .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JLlblInscribirse1)
                            .addComponent(JLlblInscribirse2)
                            .addComponent(JPlblInscribirse3))
                        .addGap(18, 18, 18)
                        .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(JPInscribirsetxtNombre)
                            .addComponent(JPInscribirsetxtCodigo, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addComponent(JPInscribirsenudCuatrimestre, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(JPInscribirse2Layout.createSequentialGroup()
                        .addComponent(JPlblInscribirse4)
                        .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JPInscribirse2Layout.createSequentialGroup()
                                .addGap(141, 141, 141)
                                .addComponent(JPInscribirsetxtAño, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(JPInscribirse2Layout.createSequentialGroup()
                                .addGap(82, 82, 82)
                                .addComponent(JPInscribirsebtnInscribirse, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(309, Short.MAX_VALUE))
        );
        JPInscribirse2Layout.setVerticalGroup(
            JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPInscribirse2Layout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JLlblInscribirse1)
                    .addComponent(JPInscribirsetxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JLlblInscribirse2)
                    .addComponent(JPInscribirsenudCuatrimestre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JPInscribirsetxtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JPlblInscribirse3))
                .addGap(18, 18, 18)
                .addGroup(JPInscribirse2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JPlblInscribirse4)
                    .addComponent(JPInscribirsetxtAño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56)
                .addComponent(JPInscribirsebtnInscribirse, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(329, Short.MAX_VALUE))
        );

        JPInscribirse.add(JPInscribirse2, "card2");

        JPanelContenedor.add(JPInscribirse, "card4");

        JPBajaMateria.setLayout(new java.awt.CardLayout());

        JPBajaMateria2.setBackground(new java.awt.Color(255, 255, 255));

        JPBMlstMateria.setBackground(new java.awt.Color(217, 217, 217));
        JPBMlstMateria.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        JPBMsp2.setViewportView(JPBMlstMateria);

        JPBMbtnDarBaja.setBackground(new java.awt.Color(0, 170, 228));
        JPBMbtnDarBaja.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        JPBMbtnDarBaja.setForeground(new java.awt.Color(255, 255, 255));
        JPBMbtnDarBaja.setText("Dar de baja");

        javax.swing.GroupLayout JPBajaMateria2Layout = new javax.swing.GroupLayout(JPBajaMateria2);
        JPBajaMateria2.setLayout(JPBajaMateria2Layout);
        JPBajaMateria2Layout.setHorizontalGroup(
            JPBajaMateria2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPBajaMateria2Layout.createSequentialGroup()
                .addGroup(JPBajaMateria2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JPBajaMateria2Layout.createSequentialGroup()
                        .addGap(367, 367, 367)
                        .addComponent(JPBMsp2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(JPBajaMateria2Layout.createSequentialGroup()
                        .addGap(409, 409, 409)
                        .addComponent(JPBMbtnDarBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(407, Short.MAX_VALUE))
        );
        JPBajaMateria2Layout.setVerticalGroup(
            JPBajaMateria2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPBajaMateria2Layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(JPBMsp2, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(JPBMbtnDarBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(329, Short.MAX_VALUE))
        );

        JPBajaMateria.add(JPBajaMateria2, "card2");

        JPanelContenedor.add(JPBajaMateria, "card5");

        javax.swing.GroupLayout JPMateriaYPromedioLayout = new javax.swing.GroupLayout(JPMateriaYPromedio);
        JPMateriaYPromedio.setLayout(JPMateriaYPromedioLayout);
        JPMateriaYPromedioLayout.setHorizontalGroup(
            JPMateriaYPromedioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
        );
        JPMateriaYPromedioLayout.setVerticalGroup(
            JPMateriaYPromedioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 749, Short.MAX_VALUE)
        );

        JPanelContenedor.add(JPMateriaYPromedio, "card6");

        javax.swing.GroupLayout JPBuscarMateriaLayout = new javax.swing.GroupLayout(JPBuscarMateria);
        JPBuscarMateria.setLayout(JPBuscarMateriaLayout);
        JPBuscarMateriaLayout.setHorizontalGroup(
            JPBuscarMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
        );
        JPBuscarMateriaLayout.setVerticalGroup(
            JPBuscarMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 749, Short.MAX_VALUE)
        );

        JPanelContenedor.add(JPBuscarMateria, "card7");

        javax.swing.GroupLayout JPRegistroAsistenciaLayout = new javax.swing.GroupLayout(JPRegistroAsistencia);
        JPRegistroAsistencia.setLayout(JPRegistroAsistenciaLayout);
        JPRegistroAsistenciaLayout.setHorizontalGroup(
            JPRegistroAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
        );
        JPRegistroAsistenciaLayout.setVerticalGroup(
            JPRegistroAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 749, Short.MAX_VALUE)
        );

        JPanelContenedor.add(JPRegistroAsistencia, "card8");

        javax.swing.GroupLayout JPRegistroNotaLayout = new javax.swing.GroupLayout(JPRegistroNota);
        JPRegistroNota.setLayout(JPRegistroNotaLayout);
        JPRegistroNotaLayout.setHorizontalGroup(
            JPRegistroNotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
        );
        JPRegistroNotaLayout.setVerticalGroup(
            JPRegistroNotaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 749, Short.MAX_VALUE)
        );

        JPanelContenedor.add(JPRegistroNota, "card9");

        javax.swing.GroupLayout JPReportesLayout = new javax.swing.GroupLayout(JPReportes);
        JPReportes.setLayout(JPReportesLayout);
        JPReportesLayout.setHorizontalGroup(
            JPReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1024, Short.MAX_VALUE)
        );
        JPReportesLayout.setVerticalGroup(
            JPReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 749, Short.MAX_VALUE)
        );

        JPanelContenedor.add(JPReportes, "card10");

        getContentPane().add(JPanelContenedor, java.awt.BorderLayout.CENTER);

        JMenuPrincipal.setBackground(new java.awt.Color(0, 170, 228));
        JMenuPrincipal.setForeground(new java.awt.Color(0, 170, 228));
        JMenuPrincipal.setBorderPainted(false);
        JMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N

        JPerfil.setText("Ver perfil");
        JPerfil.addActionListener(this::JPerfilActionPerformed);

        JMIVerPerfil.setText("Ver perfil");
        JMIVerPerfil.addActionListener(this::JMIVerPerfilActionPerformed);
        JPerfil.add(JMIVerPerfil);

        JMenuPrincipal.add(JPerfil);

        JGestion.setText("Gestión de materias");

        JMItemMateria.setText("Inscribirse a una materia");
        JMItemMateria.addActionListener(this::JMItemMateriaActionPerformed);
        JGestion.add(JMItemMateria);

        JMIDarseBaja.setText("Darse de baja a una materia");
        JMIDarseBaja.addActionListener(this::JMIDarseBajaActionPerformed);
        JGestion.add(JMIDarseBaja);

        JMIMateriaPromedio.setText("Listado de materias y promedios");
        JMIMateriaPromedio.addActionListener(this::JMIMateriaPromedioActionPerformed);
        JGestion.add(JMIMateriaPromedio);

        JMIBuscarMateria.setText("Buscar materias");
        JMIBuscarMateria.addActionListener(this::JMIBuscarMateriaActionPerformed);
        JGestion.add(JMIBuscarMateria);

        JMenuPrincipal.add(JGestion);

        JRegistros.setText("Registros");

        JMIAsistencia.setText("Registro de asistencias");
        JMIAsistencia.addActionListener(this::JMIAsistenciaActionPerformed);
        JRegistros.add(JMIAsistencia);

        JMINotas.setText("Registro de notas");
        JMINotas.addActionListener(this::JMINotasActionPerformed);
        JRegistros.add(JMINotas);

        JMenuPrincipal.add(JRegistros);

        JReportes.setText("Reportes");

        JMIReportes.setText("Reportes");
        JMIReportes.addActionListener(this::JMIReportesActionPerformed);
        JReportes.add(JMIReportes);

        JMenuPrincipal.add(JReportes);

        JSalir.setText("Salir");

        JMISalir.setText("Salir");
        JMISalir.addActionListener(this::JMISalirActionPerformed);
        JSalir.add(JMISalir);

        JMenuPrincipal.add(JSalir);

        setJMenuBar(JMenuPrincipal);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarSesionActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPVerPerfil);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_btnIniciarSesionActionPerformed

    private void JMItemMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMItemMateriaActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPInscribirse);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMItemMateriaActionPerformed

    private void JMIDarseBajaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIDarseBajaActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPBajaMateria);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIDarseBajaActionPerformed

    private void JMIMateriaPromedioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIMateriaPromedioActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPMateriaYPromedio);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIMateriaPromedioActionPerformed

    private void JMIBuscarMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIBuscarMateriaActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPBuscarMateria);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIBuscarMateriaActionPerformed

    private void JPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JPerfilActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPVerPerfil);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JPerfilActionPerformed

    private void JMIVerPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIVerPerfilActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPVerPerfil);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIVerPerfilActionPerformed

    private void JMIAsistenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIAsistenciaActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPRegistroAsistencia);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIAsistenciaActionPerformed

    private void JMINotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMINotasActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPRegistroNota);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMINotasActionPerformed

    private void JMIReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMIReportesActionPerformed
        JPanelContenedor.removeAll();
        JPanelContenedor.add(JPReportes);
        JPanelContenedor.repaint();
        JPanelContenedor.revalidate();
        JMenuPrincipal.setVisible(true);
    }//GEN-LAST:event_JMIReportesActionPerformed

    private void JMISalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMISalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_JMISalirActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new JFPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu JGestion;
    private javax.swing.JLabel JLabel7;
    private javax.swing.JLabel JLlblInscribirse1;
    private javax.swing.JLabel JLlblInscribirse2;
    private javax.swing.JMenuItem JMIAsistencia;
    private javax.swing.JMenuItem JMIBuscarMateria;
    private javax.swing.JMenuItem JMIDarseBaja;
    private javax.swing.JMenuItem JMIMateriaPromedio;
    private javax.swing.JMenuItem JMINotas;
    private javax.swing.JMenuItem JMIReportes;
    private javax.swing.JMenuItem JMISalir;
    private javax.swing.JMenuItem JMIVerPerfil;
    private javax.swing.JMenuItem JMItemMateria;
    private javax.swing.JMenuBar JMenuPrincipal;
    private javax.swing.JButton JPBMbtnDarBaja;
    private javax.swing.JList<String> JPBMlstMateria;
    private javax.swing.JScrollPane JPBMsp2;
    private javax.swing.JPanel JPBajaMateria;
    private javax.swing.JPanel JPBajaMateria2;
    private javax.swing.JPanel JPBuscarMateria;
    private javax.swing.JPanel JPInscribirse;
    private javax.swing.JPanel JPInscribirse2;
    private javax.swing.JButton JPInscribirsebtnInscribirse;
    private javax.swing.JSpinner JPInscribirsenudCuatrimestre;
    private javax.swing.JTextField JPInscribirsetxtAño;
    private javax.swing.JTextField JPInscribirsetxtCodigo;
    private javax.swing.JTextField JPInscribirsetxtNombre;
    private javax.swing.JPanel JPMateriaYPromedio;
    private javax.swing.JPanel JPRegistroAsistencia;
    private javax.swing.JPanel JPRegistroNota;
    private javax.swing.JPanel JPReportes;
    private javax.swing.JPanel JPVerPerfil;
    private javax.swing.JPanel JPanelContenedor;
    private javax.swing.JPanel JPanelPerfil;
    private javax.swing.JMenu JPerfil;
    private javax.swing.JLabel JPlblInscribirse3;
    private javax.swing.JLabel JPlblInscribirse4;
    private javax.swing.JMenu JRegistros;
    private javax.swing.JMenu JReportes;
    private javax.swing.JMenu JSalir;
    private javax.swing.JButton btnIniciarSesion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAño;
    private javax.swing.JLabel lblCarrera;
    private javax.swing.JLabel lblLegajo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JList<String> lstMaterias;
    // End of variables declaration//GEN-END:variables
}
