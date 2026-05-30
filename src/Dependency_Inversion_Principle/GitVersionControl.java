package Dependency_Inversion_Principle;

public class GitVersionControl implements IVersionControl{
    @Override
    public void commit(String message) {
        System.out.println("Committing changes to Git with message: " + message);
    }

    @Override
    public void push() {
        System.out.println("Pushing changes to remote Git repository.");
    }

    @Override
    public void pull() {
        System.out.println("Pulling changes from remote Git repository.");
    }
}

// GitVersionControl Class: This class implements the IVersionControl interface, providing specific functionality for managing version control using Git.
