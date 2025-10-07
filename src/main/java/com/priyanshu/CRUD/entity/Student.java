package com.priyanshu.CRUD.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@NoArgsConstructor       // auto-generates a default constructor
@AllArgsConstructor      // auto-generates a constructor with all fields
@Entity
@Table(name = "students") // maps this class to table "students"
public class Student {

        @Id // marks id as the primary key
        @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-generates id in DB
        private Long id;

        @Column(name = "name", nullable = false)
        private String name;

        @Column(name = "email_id", nullable = false, unique = true)
        private String email;

        @Column(name = "course_name")
        private String course;

        @Column(name = "phone_no", nullable = false, unique = true)
        private Long phone;

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getEmail() {
                return email;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public String getCourse() {
                return course;
        }

        public void setCourse(String course) {
                this.course = course;
        }

        public Long getPhone() {
                return phone;
        }

        public void setPhone(Long phone) {
                this.phone = phone;
        }
}
