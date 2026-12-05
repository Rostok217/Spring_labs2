package com.example.spring2.model;
import jakarta.persistence.*;
@Entity
@Table(name="student")
@NamedQuery(name="Student.searchNamed",query="select s from Student s where locate(lower(:lastName), lower(s.lastName)) > 0 order by s.id")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @Column(name="first_name",nullable=false,length=100)
 private String firstName;
 @Column(name="last_name",nullable=false,length=100)
 private String lastName;
 @ManyToOne(fetch=FetchType.EAGER,optional=false)
 @JoinColumn(name="group_id",nullable=false)
 private Group group;
 public Student(){}
 public Student(Long id,String firstName,String lastName,Long groupId){
  this.id=id;this.firstName=firstName;this.lastName=lastName;setGroupId(groupId);
 }
 public Long getId(){return id;}
 public void setId(Long id){this.id=id;}
 public String getFirstName(){return firstName;}
 public void setFirstName(String firstName){this.firstName=firstName;}
 public String getLastName(){return lastName;}
 public void setLastName(String lastName){this.lastName=lastName;}
 public Long getGroupId(){return group==null?null:group.getId();}
 public void setGroupId(Long id){this.group=id==null?null:new Group(id,null);}
 public void setGroup(Group g){this.group=g;}
}
