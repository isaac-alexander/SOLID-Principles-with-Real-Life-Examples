package Dependency_Inversion_Principle;

// Team class that relies on version control
public class DevelopmentTeam {

    private IVersionControl versionControl;

    public DevelopmentTeam(IVersionControl versionControl) {
        this.versionControl = versionControl;
    }

    public void makeCommit(String message) {
        versionControl.commit(message);
    }

    public void performPush() {
        versionControl.push();
    }

    public void performPull() {
        versionControl.pull();
    }
}

// DevelopmentTeam Class: This class relies on the IVersionControl interface, meaning it can work with any version control implementation that adheres to the interface. It does not need to know the details of how Git works internally.
