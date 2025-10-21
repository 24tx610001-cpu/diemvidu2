package iotstar.vn.models;

import java.io.Serializable;
import java.util.Date;

public class UserModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	//khai báo các trường
	private int id;
	private String email;
	private String username;
	private String fullname;
	private String password;
	private String avatar;
	private int roleId; // Sửa lại thành roleId cho đúng chuẩn camelCase
	private String phone;
	private Date createdDate;
	
	//tạo contructor
	public UserModel() {
		super();
	}

	public UserModel(int id, String email, String username, String fullname, String password, String avatar, int roleId,
			String phone, Date createdDate) {
		super();
		this.id = id;
		this.email = email;
		this.username = username;
		this.fullname = fullname;
		this.password = password;
		this.avatar = avatar;
		this.roleId = roleId;
		this.phone = phone;
		this.createdDate = createdDate;
	}
	
	//tạo getter và setter

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public int getRoleId() { // Sửa lại tên phương thức
		return roleId;
	}

	public void setRoleId(int roleId) { // Sửa lại tên phương thức
		this.roleId = roleId;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
	// Phương thức kiểm tra quyền Admin
	public boolean isAdmin() {
		// Giả sử role admin có ID là 1
		return this.roleId == 1;
	}
	
	//overide một số phương thức

	@Override
	public String toString() {
		return "UserModel [id=" + id + ", email=" + email + ", username=" + username + ", fullname=" + fullname
				+ ", password=" + password + ", avatar=" + avatar + ", roleId=" + roleId + ", phone=" + phone
				+ ", createdDate=" + createdDate + "]";
	}
	
	
}
