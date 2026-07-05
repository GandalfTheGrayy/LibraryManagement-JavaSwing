import javax.swing.JOptionPane;

public class YeniAdminOlustur extends javax.swing.JFrame {

    // Kayıt işlemleri sınıfı
    KayitIslemleri islemler = new KayitIslemleri();

    // Constructor: Yeni admin oluşturma ekranı bileşenlerini başlatır
    public YeniAdminOlustur() {
        initComponents();
    }

    @SuppressWarnings("unchecked")

    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        kullaniciAdi_alani = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        sifre_alani = new javax.swing.JPasswordField();
        sifreTekrar_alani = new javax.swing.JPasswordField();
        kayit_ol_butonu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Yeni Yönetici Oluşturun");
        setBounds(new java.awt.Rectangle(400, 300, 0, 0));
        setPreferredSize(new java.awt.Dimension(745, 460));

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("Kullanıcı Adı Oluşturun : ");

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel2.setText("Şifre : ");

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel3.setText("Şifre (Tekrar) : ");

        sifre_alani.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sifre_alaniActionPerformed(evt);
            }
        });

        kayit_ol_butonu.setText("Kayıt Ol");
        kayit_ol_butonu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kayit_ol_butonuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(kullaniciAdi_alani)
                                        .addComponent(sifre_alani)
                                        .addComponent(sifreTekrar_alani, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(38, 38, 38)
                                                .addComponent(kayit_ol_butonu, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap(202, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(146, 146, 146)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(kullaniciAdi_alani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(sifre_alani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(sifreTekrar_alani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(48, 48, 48)
                                .addComponent(kayit_ol_butonu)
                                .addContainerGap(223, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    private void sifre_alaniActionPerformed(java.awt.event.ActionEvent evt) {
    }

    // Kayıt ol butonuna tıklanma olayı
    private void kayit_ol_butonuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kayit_ol_butonuActionPerformed
        String kullaniciAdi = kullaniciAdi_alani.getText(); // Kullanıcı adını al
        String sifre = new String(sifre_alani.getPassword()); // Şifreyi al
        String sifreTekrar = new String(sifreTekrar_alani.getPassword()); // Şifre tekrarını al

        boolean kullaniciAdiKayitliMi = islemler.kullaniciAdiGetir(kullaniciAdi); // Kullanıcı adının kayıtlı olup olmadığını kontrol et

        // Alanların doldurulup doldurulmadığını kontrol et
        if(kullaniciAdi.equals("") || sifre.equals("") || sifreTekrar.equals("")){
            JOptionPane.showMessageDialog(this, "Lütfen alanları eksiksiz doldurunuz.");
        }
        // Kullanıcı adı zaten kayıtlı mı kontrol et
        else if(kullaniciAdiKayitliMi){
            JOptionPane.showMessageDialog(this, "Bu kullanıcı adı zaten kayıtlı.");
        }
        else{
            // Şifreler eşleşiyor mu kontrol et
            if(sifre.equals(sifreTekrar)){
                islemler.yeniKayitOlustur(kullaniciAdi, sifre); // Yeni admin kaydı oluştur
                JOptionPane.showMessageDialog(this, "Admin kaydınız başarıyla oluşturulmuştur!");
                setVisible(false); // Mevcut pencereyi gizle
                GirisYapEkrani girisYapEkrani = new GirisYapEkrani();
                girisYapEkrani.setVisible(true); // Giriş yap ekranını göster
            }
            else{
                JOptionPane.showMessageDialog(this, "Şifreler uyuşmuyor, lütfen tekrar deneyiniz...");
            }
        }
    }


    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(YeniAdminOlustur.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(YeniAdminOlustur.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(YeniAdminOlustur.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(YeniAdminOlustur.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new YeniAdminOlustur().setVisible(true);
            }
        });
    }

    // Değişkenlerin deklarasyonu
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton kayit_ol_butonu;
    private javax.swing.JTextField kullaniciAdi_alani;
    private javax.swing.JPasswordField sifreTekrar_alani;
    private javax.swing.JPasswordField sifre_alani;
    // Değişkenlerin sonu
}
