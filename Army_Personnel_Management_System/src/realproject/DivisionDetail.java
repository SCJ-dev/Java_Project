package realproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement; // parameter binding을 사용하기 위해 필요
import java.sql.ResultSet;
import java.sql.SQLException;

public class DivisionDetail extends JFrame {
    public DivisionDetail(String Divisionname, String imgpath){
        setTitle(Divisionname+" 인원현황표");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Container c = getContentPane();

        // 1. 부대 마크, 제목, 부대 소개
        JPanel jp1 = new JPanel();
        jp1.setBackground(Color.white);
        jp1.setLayout(new BorderLayout());

        JLabel jl1 = new JLabel(Divisionname+" - 현황", SwingConstants.LEFT);
        jl1.setForeground(Color.black);
        jl1.setFont(new Font("Gothic", Font.BOLD, 50));

        ImageIcon originalIcon = new ImageIcon(imgpath);
        Image scaledImg = originalIcon.getImage().getScaledInstance(260, 260, Image.SCALE_SMOOTH);
        JLabel markLabel = new JLabel(new ImageIcon(scaledImg));
        jp1.add(markLabel, BorderLayout.WEST);

        JPanel infoPanel = new JPanel(new GridLayout(4,1,4,4));
        infoPanel.setBackground(Color.white);

        JLabel infoLabel = new JLabel("별칭: 불러오는 중... | 방어지역: 불러오는 중...", SwingConstants.LEFT);
        infoLabel.setFont(new Font("Gothic", Font.BOLD, 16));

        JLabel battleLabel = new JLabel("예하부대: 불러오는 중...", SwingConstants.LEFT);
        battleLabel.setFont(new Font("Gothic", Font.BOLD, 16));

        JLabel totalLabel = new JLabel("총 병력: 0명", SwingConstants.LEFT);
        totalLabel.setFont(new Font("Gothic", Font.BOLD, 16));
        totalLabel.setForeground(Color.BLUE);

        infoPanel.add(jl1);
        infoPanel.add(infoLabel);
        infoPanel.add(battleLabel);
        infoPanel.add(totalLabel, BorderLayout.EAST);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 20));

        jp1.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        jp1.add(infoPanel, BorderLayout.CENTER);
        c.add(jp1, BorderLayout.NORTH);

        // 2. 테이블 구성
        String[] col = {"군번", "이름", "계급", "병과", "직책"};
        DefaultTableModel model = new DefaultTableModel(col, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        c.add(sp, BorderLayout.CENTER);

        // 3. 선택 인원 삭제
        JPanel lp = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton dbtn = new JButton("선택 인원 삭제");
        dbtn.addActionListener(e -> {
            int selectR = table.getSelectedRow();
            if (selectR == -1){
                JOptionPane.showMessageDialog(this, "선택할 인원을 먼저 선택하세요.", "알림", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String armynum = model.getValueAt(selectR, 0).toString();
            String name = model.getValueAt(selectR, 1).toString();

            int confirm = JOptionPane.showConfirmDialog(this, name + "(군번: "+armynum+")을 정말 삭제하겠습니까?", "삭제확인", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION){
                String delsql = "delete from soldier where army_num = ?";
                try(Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(delsql)){
                    pstmt.setString(1, armynum);
                    int result = pstmt.executeUpdate();

                    if (result > 0){
                        model.removeRow(selectR);
                        totalLabel.setText("총 병력: "+model.getRowCount()+"명");
                        JOptionPane.showMessageDialog(this, "삭제가 완료되었습니다.");
                    } else {
                        JOptionPane.showMessageDialog(this, "삭제할 데이터가 DB에 존재하지 않습니다.");
                    }
                } catch (SQLException ex){
                    JOptionPane.showMessageDialog(this, "DB 오류: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        lp.add(dbtn);
        c.add(lp, BorderLayout.SOUTH);

        String infosql = "select nickname, defense_area, subordinate_units from division where division_name = ?";
        String listsql = "select army_num, name, rank_name, branch, position from soldier where division_name = ? order by 1 desc";

        int count = 0;

        try (Connection conn = DBUtil.getConnection()){
            try(PreparedStatement pstmt = conn.prepareStatement(infosql)){
                pstmt.setString(1, Divisionname);
                try(ResultSet rs = pstmt.executeQuery()){
                    if(rs.next()){
                        String nickname = rs.getString("nickname");
                        String defenseArea = rs.getString("defense_area");
                        String majorBattles = rs.getString("subordinate_units");

                        infoLabel.setText("별칭: "+nickname+" | 방어지역: "+defenseArea);
                        battleLabel.setText("예하부대: "+majorBattles);

                    }
                }
            }

            try(PreparedStatement pstmt = conn.prepareStatement(listsql)){
                pstmt.setString(1, Divisionname);
                try(ResultSet rs = pstmt.executeQuery()){
                    while (rs.next()){
                        model.addRow(new Object[]{
                                rs.getString("army_num"),
                                rs.getString("name"),
                                rs.getString("rank_name"),
                                rs.getString("branch"),
                                rs.getString("position"),
                        });
                        count++;
                    }
                }
            }
            totalLabel.setText("총 병력: "+count);
        } catch (SQLException ex){
            JOptionPane.showMessageDialog(this, "DB 조회 오류: "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setSize(900,900);
        setVisible(true);
    }

}
