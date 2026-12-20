package realproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

public class Main extends JFrame {
    private String[] gae = {"이등병", "일병", "상병", "병장", "하사", "중사", "상사", "원사", "준위", "소위", "중위", "대위", "소령", "중령", "대령", "준장", "소장", "중장", "대장"};
    private String[] byung = {"보병", "포병", "기갑", "방공", "정보", "공병", "정보통신", "항공"};
    private String[] division = {"1사단", "3사단", "5사단", "6사단", "7사단", "9사단", "12사단", "15사단", "17사단", "21사단", "22사단", "25사단"};
    public Main(){
        setTitle("육군병력관리시스템");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();


        JPanel jp1 = new JPanel();
        jp1.setBackground(Color.white);
        JLabel jl1 = new JLabel("육군병력관리시스템");
        jl1.setForeground(Color.black);
        jl1.setFont(new Font("Gothic", Font.BOLD, 50));
        jp1.setLayout(new FlowLayout(FlowLayout.LEFT));
        JButton btn = new JButton("부대별 현황 확인");
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(Personnel::new);
            }
        });
        btn.setBackground(Color.black);
        btn.setForeground(Color.WHITE);
        btn.setLayout(new FlowLayout(FlowLayout.RIGHT));

        jp1.add(jl1);
        jp1.add(btn);
        c.add(jp1, BorderLayout.NORTH);

        JPanel bgpanel = new JPanel(new GridBagLayout()){
            Image bgimg = new ImageIcon("src/realproject/images/육군.png").getImage();

            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(bgimg, 0,0,getWidth(), getHeight(), this);
            }
        };

        // 1. 겉 패널 생성
        JPanel jp2 = new JPanel(){
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.setColor(new Color(255,255,255,180));
                g.fillRect(0,0,getWidth(), getHeight());
            }
        };
        jp2.setOpaque(false);
        jp2.setLayout(new GridLayout(7,2,10,10));
        jp2.setPreferredSize(new Dimension(400,320));


        jp2.setBackground(Color.white);
        jp2.setLayout(new GridLayout(7,2,1,1));

        jp2.setPreferredSize(new Dimension(400, 320));

        Font labelFont = new Font("Gothic", Font.BOLD, 20);

        // 군번
        JLabel anum = new JLabel("군번", SwingConstants.CENTER);
        anum.setFont(labelFont);
        anum.setForeground(Color.black);
        JTextField janum = new JTextField(10);
        jp2.add(anum);
        jp2.add(janum);

        // 이름
        JLabel name = new JLabel("이름", SwingConstants.CENTER);
        name.setFont(labelFont);
        name.setForeground(Color.black);
        JTextField jtname = new JTextField(20);
        jp2.add(name);
        jp2.add(jtname);

        // 계급
        JLabel clas = new JLabel("계급", SwingConstants.CENTER);
        clas.setFont(labelFont);
        clas.setForeground(Color.black);
        JComboBox<String> combo = new JComboBox<>(gae);
        jp2.add(clas);
        jp2.add(combo);

        // 소속 부대
        JLabel depart = new JLabel("소속 부대", SwingConstants.CENTER);
        depart.setFont(labelFont);
        depart.setForeground(Color.black);
        JComboBox<String> combo2 = new JComboBox<>(division);
        jp2.add(depart);
        jp2.add(combo2);

        // 병과
        JLabel major = new JLabel("병과", SwingConstants.CENTER);
        major.setFont(labelFont);
        major.setForeground(Color.black);
        JComboBox<String> combo1 = new JComboBox<>(byung);
        jp2.add(major);
        jp2.add(combo1);

        // 직책
        JLabel mma = new JLabel("직책", SwingConstants.CENTER);
        mma.setFont(labelFont);
        mma.setForeground(Color.black);
        JTextField mmaa = new JTextField(10);
        jp2.add(mma);
        jp2.add(mmaa);


        // 버튼
        JButton btn1 = new JButton("등록");
        JButton btn2 = new JButton("취소");
        jp2.add(btn1);
        jp2.add(btn2);

        btn1.addActionListener(e -> {
            String a_name = jtname.getText().trim();
            String a_num = janum.getText().trim();
            String a_clas = (String)combo.getSelectedItem();
            String a_div = (String)combo2.getSelectedItem();
            String a_major = (String)combo1.getSelectedItem();
            String a_mmaa = mmaa.getText().trim();

            if (a_name.isEmpty() || a_num.isEmpty() || a_clas.isEmpty() || a_div.isEmpty() || a_major.isEmpty()|| a_mmaa.isEmpty()){
                JOptionPane.showMessageDialog(null, "빈칸 없이 다 적어주십시오", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String sql = "{CALL sp_register_soldier(?,?,?,?,?,?)}";
            try(Connection conn = DBUtil.getConnection();
                CallableStatement cstmt = conn.prepareCall(sql)){
                //1. 프로시저에 IN 매개변수에 값 넣기
                cstmt.setString(1, a_num);
                cstmt.setString(2, a_name);
                cstmt.setString(3, a_clas);
                cstmt.setString(4, a_div);
                cstmt.setString(5, a_major);
                cstmt.setString(6, a_mmaa);

                cstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "병력 등록이 완료되었습니다.");

                jtname.setText("");
                janum.setText("");
                mmaa.setText("");

            } catch (SQLException ex){
                if (ex.getErrorCode() == 1062){
                    JOptionPane.showMessageDialog(this, "이미 등록된 군번입니다.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "DB 오류: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btn2.addActionListener(e -> {
            jtname.setText("");
            janum.setText("");
            mmaa.setText("");
        });

        bgpanel.add(jp2);
        c.add(bgpanel, BorderLayout.CENTER);

        setSize(900,900);
        setVisible(true);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(Main::new);
    }
}
