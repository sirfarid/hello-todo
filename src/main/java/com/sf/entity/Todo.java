package com.sf.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.sf.converter.BooleanToCharConverter;

@Entity
@Table(name = "todos", schema= "dev_user_farid")
public class Todo {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "todoSeqGen")
	@SequenceGenerator(name = "todoSeqGen", sequenceName = "TODO_SEQ", allocationSize = 1)
	@Column(name = "todo_id")
	private long id;
	
	@Column(name = "todo_task")
	private String task;
	
	@Column(name = "todo_due_date")
	private LocalDate dueDate;
	
	@Column(name = "todo_is_done")
	@Convert(converter = BooleanToCharConverter.class)
	private boolean isDone;
	
	@Column(name = "todo_completion_date")
	private LocalDate completionDate;
	
	@Column(name = "todo_create_date")
	private LocalDate createDate;

	@PrePersist
	private void beforePersist() {
		createDate = LocalDate.now();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTask() {
		return task;
	}

	public void setTask(String task) {
		this.task = task;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public boolean isDone() {
		return isDone;
	}

	public void setDone(boolean isDone) {
		this.isDone = isDone;
	}

	public LocalDate getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(LocalDate completionDate) {
		this.completionDate = completionDate;
	}

	public LocalDate getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}

}
