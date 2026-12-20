package realproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Personnel extends JFrame {
    private String[] division = {"1사단", "3사단", "5사단", "6사단", "7사단", "9사단", "12사단", "15사단", "17사단", "21사단", "22사단", "25사단"};
    private String[] imgpath = {"src/realproject/images/1사단.png","src/realproject/images/3사단.png","src/realproject/images/5사단.png","src/realproject/images/6사단.png", "src/realproject/images/7사단.png", "src/realproject/images/9사단.png", "src/realproject/images/12사단.png", "src/realproject/images/15사단.png", "src/realproject/images/17사단.png", "src/realproject/images/21사단.png", "src/realproject/images/22사단.png", "src/realproject/images/25사단.png"};
    public Personnel(){
        setTitle("인원현황표");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Container c = getContentPane();

        JPanel jp1 = new JPanel();
        jp1.setBackground(Color.white);
        JLabel jl1 = new JLabel("육군병력관리시스템 - 부대별 현황");
        jl1.setForeground(Color.black);
        jl1.setFont(new Font("Gothic", Font.BOLD, 50));
        jp1.setLayout(new FlowLayout(FlowLayout.LEFT));

        JButton mbtn = new JButton("메인화면");
        mbtn.setBackground(Color.BLACK);
        mbtn.setForeground(Color.white);
        mbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(Main :: new);
            }
        });


        jp1.add(jl1);
        jp1.add(mbtn);
        c.add(jp1, BorderLayout.NORTH);

        // 메인 화면
        JPanel jp2 = new JPanel();
        jp2.setLayout(new GridLayout(4,3, 5, 5));
        jp2.setBackground(Color.black);
        for (int i = 0; i < division.length; i++) {
            String currentUnit = division[i];
            String currentImgPath = imgpath[i];

            // 이미지 불러옴
            ImageIcon originalIcon = new ImageIcon(imgpath[i]);
            Image scaledImg = originalIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            JButton btn = new JButton(currentUnit, new ImageIcon(scaledImg));

            btn.setFont(new Font("Gothic", Font.BOLD, 20));
            btn.setForeground(Color.BLACK);
            btn.setHorizontalTextPosition(SwingUtilities.CENTER);
            btn.setVerticalTextPosition(SwingUtilities.BOTTOM);

            btn.setBackground(Color.white);

            btn.addActionListener(e -> SwingUtilities.invokeLater(() -> new DivisionDetail(currentUnit, currentImgPath)));

            jp2.add(btn);
        }

        c.add(jp2);

        setSize(900, 900);
        setVisible(true);
    }
    public static void main(String[] args){
        SwingUtilities.invokeLater(Personnel::new);
    }
}