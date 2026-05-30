package Dependency_Inversion_Principle;

public interface IVersionControl {
    void commit(String message);
    void push();
    void pull();
}

// IVersionControl Interface: This defines the operations that any version control system should support, like commit, push, and pull. It serves as an abstraction that decouples high-level code from low-level implementations.
