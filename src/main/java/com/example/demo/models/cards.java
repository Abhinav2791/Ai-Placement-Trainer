package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class cards {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String src1;
	private String alt1;
	private String percentage1;
	private String src2;
	private String alt2;
	private String percentage2;
	private String src3;
	private String alt3;
	private String percentage3;
	private String src4;
	private String alt4;
	private String percentage4;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSrc1() {
		return src1;
	}

	public void setSrc1(String src1) {
		this.src1 = src1;
	}

	public String getAlt1() {
		return alt1;
	}

	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}

	public String getPercentage1() {
		return percentage1;
	}

	public void setPercentage1(String percentage1) {
		this.percentage1 = percentage1;
	}

	public String getSrc2() {
		return src2;
	}

	public void setSrc2(String src2) {
		this.src2 = src2;
	}

	public String getAlt2() {
		return alt2;
	}

	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}

	public String getPercentage2() {
		return percentage2;
	}

	public void setPercentage2(String percentage2) {
		this.percentage2 = percentage2;
	}

	public String getSrc3() {
		return src3;
	}

	public void setSrc3(String src3) {
		this.src3 = src3;
	}

	public String getAlt3() {
		return alt3;
	}

	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}

	public String getPercentage3() {
		return percentage3;
	}

	public void setPercentage3(String percentage3) {
		this.percentage3 = percentage3;
	}

	public String getSrc4() {
		return src4;
	}

	public void setSrc4(String src4) {
		this.src4 = src4;
	}

	public String getAlt4() {
		return alt4;
	}

	public void setAlt4(String alt4) {
		this.alt4 = alt4;
	}

	public String getPercentage4() {
		return percentage4;
	}

	public void setPercentage4(String percentage4) {
		this.percentage4 = percentage4;
	}

	public cards() {
		super();
		// TODO Auto-generated constructor stub
	}

	public cards(Long id, String src1, String alt1, String percentage1, String src2, String alt2, String percentage2,
			String src3, String alt3, String percentage3, String src4, String alt4, String percentage4) {
		super();
		this.id = id;
		this.src1 = src1;
		this.alt1 = alt1;
		this.percentage1 = percentage1;
		this.src2 = src2;
		this.alt2 = alt2;
		this.percentage2 = percentage2;
		this.src3 = src3;
		this.alt3 = alt3;
		this.percentage3 = percentage3;
		this.src4 = src4;
		this.alt4 = alt4;
		this.percentage4 = percentage4;
	}

}
