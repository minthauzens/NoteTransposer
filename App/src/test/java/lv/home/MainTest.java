package lv.home;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.fasterxml.jackson.databind.ObjectMapper;

import lv.home.note.Note;

public class MainTest {

    @TempDir
    File tempDir;

    @Test
    void mainTransposesNotesCorrectly() throws IOException {
        File inputFile = new File(tempDir, "input.json");
        File outputFile = new File(tempDir, "output.json");

        String inputJson = "[[4,1],[4,2]]";
        Files.writeString(inputFile.toPath(), inputJson);

        String[] args = { inputFile.getAbsolutePath(), "2", outputFile.getAbsolutePath() };
        Main.main(args);

        String outputJson = Files.readString(outputFile.toPath());
        ObjectMapper mapper = new ObjectMapper();
        Note[] notes = mapper.readValue(outputJson, Note[].class);

        assertEquals(new Note(4, 3), notes[0]);
        assertEquals(new Note(4, 4), notes[1]);
    }

    @Test
    void mainThrowsWhenWrongNumberOfArgs() {
        assertThrows(IllegalArgumentException.class, () -> Main.main(new String[] {}));
    }

    @Test
    void mainThrowsWhenIntervalIsNotInt() {
        File dummyInput = new File(tempDir, "input.json");
        assertThrows(IllegalArgumentException.class,
                () -> Main.main(new String[] { dummyInput.getAbsolutePath(), "abc", "out.json" }));
    }

    @Test
    void testStringProvidedWithTask() throws IOException {
        File inputFile = new File(tempDir, "input.json");
        File outputFile = new File(tempDir, "output.json");

        // setup input file
        String inputJson = "[[2,1],[2,6],[2,1],[2,8],[2,1],[2,9],[2,1],[2,6],[2,1],[2,8],[2,1],[2,9],[2,1],[2,11],[2,1],[2,8],[2,1],[2,9],\n"
                + //
                "[2,1],[2,11],[2,1],[3,1],[2,1],[2,9],[2,1],[2,11],[2,1],[3,1],[2,1],[3,2],[2,1],[2,11],[2,1],[3,1],[2,1],[2,9\n"
                + //
                "],[2,1],[2,11],[2,1],[2,8],[2,1],[2,9],[2,1],[2,6],[2,1],[2,8],[2,1],[2,5],[2,1],[2,6],[2,1],[2,1],[2,1],[2,2]\n"
                + //
                ",[2,1],[1,11],[2,1],[2,1],[2,1],[1,9],[2,1],[1,11],[2,1],[1,8],[2,1],[1,9],[2,1],[1,6],[2,1],[1,11],[2,1],[1,\n"
                + //
                "8],[2,1],[1,9],[2,1],[1,6],[2,1],[1,8],[2,1],[1,5],[2,1],[1,6]]";

        Files.writeString(inputFile.toPath(), inputJson);

        // act
        String[] args = { inputFile.getAbsolutePath(), "-3", outputFile.getAbsolutePath() };
        Main.main(args);

        // assert output file
        String outputJson = Files.readString(outputFile.toPath());

        String outputPerTaskDescription = "[[1,10],[2,3],[1,10],[2,5],[1,10],[2,6],[1,10],[2,3],[1,10],[2,5],[1,10],[2,6],[1,10],[2,8],[1,10],[2,5],[\n"
                + //
                "1,10],[2,6],[1,10],[2,8],[1,10],[2,10],[1,10],[2,6],[1,10],[2,8],[1,10],[2,10],[1,10],[2,11],[1,10],[2,8\n"
                + //
                "],[1,10],[2,10],[1,10],[2,6],[1,10],[2,8],[1,10],[2,5],[1,10],[2,6],[1,10],[2,3],[1,10],[2,5],[1,10],[2,2]\n"
                + //
                ",[1,10],[2,3],[1,10],[1,10],[1,10],[1,11],[1,10],[1,8],[1,10],[1,10],[1,10],[1,6],[1,10],[1,8],[1,10],[1,\n"
                + //
                "5],[1,10],[1,6],[1,10],[1,3],[1,10],[1,8],[1,10],[1,5],[1,10],[1,6],[1,10],[1,3],[1,10],[1,5],[1,10],[1,2]\n"
                + //
                ",[1,10],[1,3]]";
        assertEquals(outputJson, outputPerTaskDescription.replace("\n", "")); // remove linebreaks
    }
}
