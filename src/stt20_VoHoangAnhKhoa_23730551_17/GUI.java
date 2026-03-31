package stt20_VoHoangAnhKhoa_23730551_17;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class GUI extends JFrame implements ActionListener {

	JTextField txtMa, txtHoTen, txtThamNien, txtSDT, txtTim;
	JComboBox<String> cboChuyenMon, cboTableChuyenMon;
	JButton btnTim, btnThem, btnLamMoi, btnXoa, btnLuu;
	DefaultTableModel model;
	JTable table;
	quanly_KTV list = new quanly_KTV();
	String path = "src/stt20_VoHoangAnhKhoa_23730551_17/data.dat";

	public GUI() {
		setTitle("Kiểm Tra Giữa Kỳ 20 Võ Hoàng Anh Khoa 23730551");
		setSize(750, 400);
		createGUI();
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		setVisible(true);
	}

	private void createGUI() {
		Dimension setPreField = new Dimension(0, 30);
		Dimension setPreLabel = new Dimension(100, 30);
		JPanel pnMain = new JPanel(new BorderLayout());
		add(pnMain);
//		JPanel North
		JPanel pnNorth = new JPanel();
		pnMain.add(pnNorth, BorderLayout.NORTH);
		JLabel lblTitle = new JLabel("THÔNG TIN KỸ THUẬT VIÊN", JLabel.CENTER);
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		pnNorth.add(lblTitle);
//		JPanel Center
		JPanel pnCenter = new JPanel(new BorderLayout());
		pnMain.add(pnCenter, BorderLayout.CENTER);
		JPanel pnForm = new JPanel(new GridLayout(3, 1, 10, 10));
		pnCenter.add(pnForm, BorderLayout.NORTH);
//		Panel Ma
		JPanel pnMa = new JPanel(new BorderLayout());
		pnForm.add(pnMa);
		JLabel lblMa = new JLabel("Mã KTV");
		lblMa.setPreferredSize(setPreLabel);
		pnMa.add(lblMa, BorderLayout.WEST);
		txtMa = new JTextField("N00");
		txtMa.setPreferredSize(setPreField);
		pnMa.add(txtMa, BorderLayout.CENTER);
//		Panel HoTen va ThamNien
		JPanel pnHoTenThamNien = new JPanel(new BorderLayout(10, 10));
		pnForm.add(pnHoTenThamNien);
		JPanel pnHoTen = new JPanel(new BorderLayout());
		JPanel pnThamNien = new JPanel(new BorderLayout());
		pnHoTenThamNien.add(pnHoTen, BorderLayout.CENTER);
		pnHoTenThamNien.add(pnThamNien, BorderLayout.EAST);
//		Ho Ten
		JLabel lblHoTen = new JLabel("Họ Tên KTV");
		lblHoTen.setPreferredSize(setPreLabel);
		txtHoTen = new JTextField("Võ Hoàng Anh Khoa");
		txtHoTen.setPreferredSize(new Dimension(200, 30));
		pnHoTen.add(lblHoTen, BorderLayout.WEST);
		pnHoTen.add(txtHoTen, BorderLayout.CENTER);
//		Tham nien
		JLabel lblThamNien = new JLabel("Thâm niên");
		lblThamNien.setPreferredSize(setPreLabel);
		txtThamNien = new JTextField("2");
		txtThamNien.setPreferredSize(new Dimension(180, 30));
		pnThamNien.add(lblThamNien, BorderLayout.WEST);
		pnThamNien.add(txtThamNien, BorderLayout.CENTER);
//		Chuyen mon va sdt

		JPanel pnChuyenMonSDT = new JPanel(new BorderLayout(10, 10));
		pnForm.add(pnChuyenMonSDT);
		JPanel pnChuyenMon = new JPanel(new BorderLayout());
		JPanel pnSDT = new JPanel(new BorderLayout());
		pnChuyenMonSDT.add(pnChuyenMon, BorderLayout.WEST);
		pnChuyenMonSDT.add(pnSDT, BorderLayout.CENTER);
//		chuyen mon
		JLabel lblChuyenMon = new JLabel("Chuyên Môn");
		lblChuyenMon.setPreferredSize(setPreLabel);
		cboChuyenMon = new JComboBox<String>();
		cboChuyenMon.addItem("Máy tính");
		cboChuyenMon.addItem("Điện lực");
		cboChuyenMon.addItem("Điện lạnh");
		pnChuyenMon.add(lblChuyenMon, BorderLayout.WEST);
		pnChuyenMon.add(cboChuyenMon, BorderLayout.CENTER);
//		so dien thoai
		JLabel lblSDT = new JLabel("Điện thoại");
		lblSDT.setPreferredSize(setPreLabel);
		txtSDT = new JTextField("123456789");
		pnSDT.add(lblSDT, BorderLayout.WEST);
		pnSDT.add(txtSDT, BorderLayout.CENTER);
//		Panel Table
		JPanel pnTable = new JPanel(new BorderLayout());
		pnCenter.add(pnTable, BorderLayout.CENTER);

		model = new DefaultTableModel(new String[] { "Mã KTV", "Tên KTV", "Thâm niên", "Chuyên môn", "Số điện thoại" },
				0) {

			@Override
			public boolean isCellEditable(int row, int column) {
				if (column == 0)
					return false;
				return true;
			}

		};
		table = new JTable(model);
		JScrollPane scroll = new JScrollPane(table);
		pnTable.add(scroll, BorderLayout.CENTER);

		cboTableChuyenMon = new JComboBox<String>();
		cboTableChuyenMon.addItem("Máy tính");
		cboTableChuyenMon.addItem("Điện lực");
		cboTableChuyenMon.addItem("Điện lạnh");
		table.getColumnModel().getColumn(3).setCellEditor(new DefaultCellEditor(cboTableChuyenMon));
		;


		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				int row = table.getSelectedRow();
				if (row >= 0) {
					showTableToForm(row);
				}
			}

		});

//		Jpanl South
		JPanel pnSouth = new JPanel(new GridLayout(1, 2, 10, 10));
		pnMain.add(pnSouth, BorderLayout.SOUTH);
//		Panel tim
		JPanel pnTim = new JPanel();
		pnSouth.add(pnTim);
		JLabel lblTim = new JLabel("Nhập mã KTV cần tìm: ");
		txtTim = new JTextField();
		txtTim.setPreferredSize(new Dimension(120, 30));
		btnTim = new JButton("Tìm");
		pnTim.add(lblTim);
		pnTim.add(txtTim);
		pnTim.add(btnTim);
//		Panel button 
		JPanel pnButton = new JPanel();
		pnSouth.add(pnButton);
		btnThem = new JButton("Thêm");
		btnLamMoi = new JButton("Làm mới");
		btnXoa = new JButton("Xoá");
		btnLuu = new JButton("Lưu File");
		pnButton.add(btnThem);
		pnButton.add(btnLamMoi);
		pnButton.add(btnXoa);
		pnButton.add(btnLuu);

		btnThem.addActionListener(this);
		btnLamMoi.addActionListener(this);
		btnXoa.addActionListener(this);
		btnLuu.addActionListener(this);
		btnTim.addActionListener(this);

		loadDataFromFile();
	}

	private void loadDataFromFile() {
		list = DataFile.readFromBin(path);
		loadDataToTable();

	}

	private void loadDataToTable() {
		model.setRowCount(0);
		for (KTV ktv : list.getList()) {
			model.addRow(
					new Object[] { ktv.getMa(), ktv.getHoTen(), ktv.getThamNien(), ktv.getChuyenMon(), ktv.getSdt() });
		}
	}

	private void showTableToForm(int row) {
		txtMa.setText(model.getValueAt(row, 0).toString());
		txtHoTen.setText(model.getValueAt(row, 1).toString());
		txtThamNien.setText(model.getValueAt(row, 2).toString());
		cboChuyenMon.setSelectedItem(model.getValueAt(row, 3).toString());
		txtSDT.setText(model.getValueAt(row, 4).toString());
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnThem) {
			String ma = txtMa.getText().trim();
			String hoTen = txtHoTen.getText().trim();
			String thamNien = txtThamNien.getText().trim();
			String chuyenMon = cboChuyenMon.getSelectedItem().toString();
			String sdt = txtSDT.getText().trim();

			if (ma.isEmpty()) {
				txtMa.requestFocus();
				txtMa.selectAll();
				JOptionPane.showMessageDialog(this, "Mã không được trống", "Thông báo", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (hoTen.isEmpty()) {
				txtHoTen.requestFocus();
				txtHoTen.selectAll();
				JOptionPane.showMessageDialog(this, "Họ tên không được trống", "Thông báo", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (thamNien.isEmpty()) {
				txtThamNien.requestFocus();
				txtThamNien.selectAll();
				JOptionPane.showMessageDialog(this, "Thâm niên không được trống", "Thông báo",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (sdt.isEmpty()) {
				txtSDT.requestFocus();
				txtSDT.selectAll();
				JOptionPane.showMessageDialog(this, "Số điện thoại không được trống", "Thông báo",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			int thamNiem_int = 0;
			try {
				thamNiem_int = Integer.parseInt(thamNien);
				if (thamNiem_int <= 0) {
					JOptionPane.showMessageDialog(this, "Thâm niên phải lớn hơn 0", "Thông báo",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
			} catch (Exception e2) {
				JOptionPane.showMessageDialog(this, "Thâm niên phải là số hợp lệ", "Thông báo",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			KTV ktv = new KTV(ma, hoTen, chuyenMon, sdt, thamNiem_int);
			boolean check = list.themKTV(ktv);
			if (!check) {
				JOptionPane.showMessageDialog(this, "Mã không được thêm trùng", "Thông báo", JOptionPane.ERROR_MESSAGE);
				return;
			}
			loadDataToTable();
			JOptionPane.showMessageDialog(this, "Thêm thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
		}

		if (e.getSource() == btnLamMoi) {
			txtMa.setText("");
			txtHoTen.setText("");
			txtThamNien.setText("");
			txtSDT.setText("");
			cboChuyenMon.setSelectedIndex(0);
			txtMa.requestFocus();
			table.clearSelection();
		}

		if (e.getSource() == btnTim) {
			String ma = txtTim.getText().trim();
			if (ma.isBlank()) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn mã cần tìm", "Thông báo", JOptionPane.ERROR_MESSAGE);
				return;
			}
			KTV ktv = list.timKTV(ma);
			if (ktv == null) {
				JOptionPane.showMessageDialog(this, "Không tìm thấy kỹ thuật viên", "Thông báo",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			for (int i = 0; i < table.getRowCount(); i++) {
				if (table.getValueAt(i, 0).toString().equals(ma)) {
					showTableToForm(i);
					table.setRowSelectionInterval(i, i);
					table.scrollRectToVisible(table.getCellRect(i, 0, true));
					break;
				}
			}
		}
		if (e.getSource() == btnXoa) {
			int rows[] = table.getSelectedRows();
			if (rows.length == 0) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng muốn xoá", "Thông báo",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			int choice = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xoá?", "Thông báo",
					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
			if (choice == JOptionPane.YES_OPTION) {
				for (int i = rows.length - 1; i >= 0; i--) {
					String ma = table.getValueAt(rows[i], 0).toString();
					list.xoaKTV(ma);
				}
				loadDataToTable();
			}
		}
		if (e.getSource() == btnLuu) {
			if (table.isEditing()) {
				table.getCellEditor().stopCellEditing();
			}
			for (int i = 0; i < table.getRowCount(); i++) {
				String ma = model.getValueAt(i, 0).toString();
				KTV ktv = list.timKTV(ma);
				if (ktv != null) {
					ktv.setHoTen(model.getValueAt(i, 1).toString());
					ktv.setThamNien(Integer.parseInt(model.getValueAt(i, 2).toString()));
					ktv.setChuyenMon(model.getValueAt(i, 3).toString());
					ktv.setSdt(model.getValueAt(i, 4).toString());
				}
			}
			boolean ok = DataFile.saveToBin(list, path);
			if (!ok) {
				JOptionPane.showMessageDialog(this, "Lưu không thành công", "Thông báo", JOptionPane.ERROR_MESSAGE);
				return;
			}
			JOptionPane.showMessageDialog(this, "Lưu thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
		}

	}
}
