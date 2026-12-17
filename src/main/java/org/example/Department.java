package org.example;

import util.Util;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
private String departmentId;
private String departmentName;
private static int nextId = 1;


    /**
     * Checks if a department name contains only letters or spaces.
     *
     * @param departmentName the name to validate
     * @return true if the name is valid, otherwise false
     */
    public static boolean isDepartmentNameValid(String departmentName) {

        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {

            char c = departmentName.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Creates a department with a validated name
     * and an automatically generated ID.
     *
     * @param departmentName the department name
     */
    public Department(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {

            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);

        } else {

            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Updates the department name only if it is valid.
     *
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

}
