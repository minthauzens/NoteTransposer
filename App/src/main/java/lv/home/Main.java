package lv.home;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;

import lv.home.note.Note;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length != 3)
            throw new IllegalArgumentException("the program has to be executed with three parameters");
        File inputFile = new File(args[0]);
        File outputFile = new File(args[2]);

        int semitoneInterval;
        try {
            semitoneInterval = Integer.valueOf(args[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Can't parse second argument, has to be an int");
        }

        ObjectMapper mapper = new ObjectMapper();

        String inputJson = Files.readString(inputFile.toPath());
        Note[] notes;
        try {
            notes = mapper.readValue(inputJson, Note[].class);
        } catch (ValueInstantiationException e) {
            System.out.println(e.getOriginalMessage());
            return;
        }

        List<Note> transposedNotes = new ArrayList<>();
        for (Note note : notes) {
            transposedNotes.add(note.transpose(semitoneInterval));
        }

        mapper.writeValue(outputFile, transposedNotes);

        System.out.println("Success file (" + args[2] + ") written successfully!");
    }
}