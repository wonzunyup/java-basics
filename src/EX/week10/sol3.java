package EX.week10;

class SecretNotebook {
    private int num = 0;
    private Note[] notes = new Note[3];

    private class Note {
        private int number;
        private String content;
        public Note(int number, String content) {
            this.number = number;
            this.content = content;
        }
        public void printNote() { System.out.print("메모 #" + number + ": "); }
    }

    public void addNote(String content) {
        if (num < 3)
            notes[num++] = new Note(num, content);
        else System.out.println("메모는 쵀대 3개까지만 저장할 수 있습니다.");
    }

    public void showNotes() {
        for (int i = 0; i < num; i++) {
            notes[i].printNote();
            System.out.println(notes[i].content);
        }
    }
}

public class sol3 {
    public static void main(String[] args) {
        SecretNotebook notebook = new SecretNotebook();
        notebook.addNote("첫 번째 비밀");
        notebook.addNote("두 번째 비밀");
        notebook.addNote("세 번째 비밀");
        notebook.addNote("이건 저장 안돼요");
        notebook.showNotes();
    }
}
