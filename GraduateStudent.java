public class GraduateStudent extends Student {
    private String researchTopic;

    public GraduateStudent(String id, String fullName, Group group, String researchTopic) {
        super(id, fullName, group);
        this.researchTopic = researchTopic == null ? "" : researchTopic;
    }

    public String getResearchTopic() {
        return researchTopic;
    }

    public void setResearchTopic(String topic) {
        researchTopic = topic == null ? "" : topic;
    }
}
