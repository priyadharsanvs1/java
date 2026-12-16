/**
 * Q6. University Hierarchy
 * Multilevel lifecycle: Institution -> College -> Department.
 * Uses constructors for build messages and AutoCloseable.close() for deterministic
 * cleanup messages (since Object.finalize() is deprecated in modern Java).
 *
 * ANSWER (in comments): Why is the cleanup order the reverse of the build order?
 * -> Build order is top-down (Institution -> College -> Department) because each
 *    child layer depends on its parent layer already being initialized.
 * -> Cleanup order must be bottom-up / reverse (Department -> College -> Institution)
 *    because a Department's cleanup may still depend on resources or state held by
 *    College and Institution. Destroying the base layers first would invalidate
 *    state that the derived layers rely on during teardown.
 */
public class Q06_UniversityHierarchy {

    static class Institution implements AutoCloseable {
        private final String name;
        private final String location;

        public Institution(String name, String location) {
            this.name = name;
            this.location = location;
            System.out.println("[Build]   1. Institution constructed: " + name + " (" + location + ")");
        }

        @Override
        public void close() {
            System.out.println("[Cleanup] 3. Institution cleaned up: " + name);
        }
    }

    static class College extends Institution {
        private final String affiliatedUniversity;
        private final int numberOfDepartments;

        public College(String name, String location,
                       String affiliatedUniversity, int numberOfDepartments) {
            super(name, location);
            this.affiliatedUniversity = affiliatedUniversity;
            this.numberOfDepartments = numberOfDepartments;
            System.out.println("[Build]   2. College constructed: affiliated to "
                    + affiliatedUniversity + ", depts=" + numberOfDepartments);
        }

        @Override
        public void close() {
            System.out.println("[Cleanup] 2. College cleaned up: " + affiliatedUniversity);
            super.close(); // parent cleanup runs AFTER child cleanup
        }
    }

    static class Department extends College {
        private final String deptName;
        private final String hod;

        public Department(String instName, String location,
                          String affiliatedUniversity, int numberOfDepartments,
                          String deptName, String hod) {
            super(instName, location, affiliatedUniversity, numberOfDepartments);
            this.deptName = deptName;
            this.hod = hod;
            System.out.println("[Build]   3. Department constructed: " + deptName + " (HOD: " + hod + ")");
        }

        @Override
        public void close() {
            System.out.println("[Cleanup] 1. Department cleaned up: " + deptName + " (HOD: " + hod + ")");
            super.close(); // College cleanup runs next, then Institution
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Creating Department inside try-with-resources ===");
        try (Department csDept = new Department(
                "National Institute of Technology", "Bengaluru",
                "VTU", 10,
                "Computer Science & Engineering", "Dr. Kavita Rao")) {
            System.out.println("--- Department active and in use ---");
        }
        System.out.println("=== Teardown Complete ===");
    }
}
