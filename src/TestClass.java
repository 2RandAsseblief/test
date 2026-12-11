
public class TestClass {
    String classAttr;
    private int Id;
    final Boolean nonChangeable = true; /* The final modifier means the value cannot be changed after assignment. */

    // Constructor
    TestClass(String classAttr, int Id) {
        this.classAttr = classAttr;
        this.Id = Id;
    }
    
    // Getter function for id
    int getId() {
        return Id;
    }

    void SetId(int Id) {
        this.Id = Id;
    }

    void delName() {
        this.classAttr = null;
    }
}



