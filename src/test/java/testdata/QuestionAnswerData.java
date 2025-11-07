package testdata;

public class QuestionAnswerData {
    private final int questionIndex;
    private final String expectedAnswer;

    public QuestionAnswerData(int questionIndex, String expectedAnswer) {
        this.questionIndex = questionIndex;
        this.expectedAnswer = expectedAnswer;
    }

    public int getQuestionIndex() {
        return questionIndex;
    }

    public String getExpectedAnswer() {
        return expectedAnswer;
    }

    @Override
    public String toString() {
        return "Question " + questionIndex;
    }
}