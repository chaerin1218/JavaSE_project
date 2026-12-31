package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {

	private String studentId;
	private String name;
	private String major;
	private int grade;

	// 생성자: 학생 객체를 생성할 때 학생 정보를 초기화
	public Student(String studentId, String name, String major, int grade) throws InvalidGradeException {

		this.studentId = studentId;
		this.name = name;
		this.major = major;

		// setGrade()를 호출하여 학년 범위 검사 후 저장
		setGrade(grade);
	}

	public String getStudentId() {
		return studentId;
	}

	public String getName() {
		return name;
	}

	public String getMajor() {
		return major;
	}

	public int getGrade() {
		return grade;
	}

	// 학년을 변경하는 Setter 메서드
	public void setGrade(int grade) throws InvalidGradeException {
		// 학년이 1보다 작거나 4보다 크면 예외 발생
		if (grade < 1 || grade > 4) {

			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
		}

		this.grade = grade;
	}

}
