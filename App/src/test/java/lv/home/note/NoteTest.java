package lv.home.note;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class NoteTest {

    @Test
    void createValidNoteFromFrequency() {
        Note note = new Note(0); // octave 0, noteNumber 1;
        assertEquals(0, note.frequency());
        assertEquals(new Octave(0), note.getOctave());
        assertEquals(new NoteNumber(1), note.getNoteNumber());
    }

    @Test
    void createValidNoteFromOctaveAndNoteNumber() {
        Note note = new Note(2, 5); // octave 2, noteNumber 5;
        assertEquals(new Octave(2), note.getOctave());
        assertEquals(new NoteNumber(5), note.getNoteNumber());
    }

    @Test
    void minimumNoteAllowed() {
        Note min = new Note(-3, 10);
        assertEquals(-3, min.getOctave().value());
        assertEquals(10, min.getNoteNumber().value());
    }

    @Test
    void maximumNoteAllowed() {
        Note max = new Note(5, 1);
        assertEquals(5, max.getOctave().value());
        assertEquals(1, max.getNoteNumber().value());
    }

    @Test
    void throwsWhenFrequencyTooLow() {
        int belowMin = Note.MIN_VALUE - 1;

        assertThrows(IllegalArgumentException.class,
                () -> new Note(belowMin));
    }

    @Test
    void throwsWhenFrequencyTooHigh() {
        int aboveMax = Note.MAX_VALUE + 1;

        assertThrows(IllegalArgumentException.class,
                () -> new Note(aboveMax));
    }

    @Test
    void throwsWhenOctaveOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new Note(-4, 5));
        assertThrows(IllegalArgumentException.class, () -> new Note(6, 5));
    }

    @Test
    void throwsWhenNoteNumberOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new Note(0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Note(0, 13));
    }

    @Test
    void transposeMovesBySemitones() {
        Note c4 = new Note(4, 1); // Middle C
        Note d4 = c4.transpose(2);
        assertEquals(4, d4.getOctave().value());
        assertEquals(3, d4.getNoteNumber().value());
    }

    @Test
    void toArrayAndFromArrayAreInverse() {
        Note note = new Note(3, 7);
        int[] arr = note.toArray();
        assertArrayEquals(new int[] { 3, 7 }, arr);

        Note fromArr = Note.fromArray(arr);
        assertEquals(note, fromArr);
    }

    @Test
    void fromArrayThrowsWhenWrongLength() {
        assertThrows(IllegalArgumentException.class, () -> Note.fromArray(new int[] { 1 }));
        assertThrows(IllegalArgumentException.class, () -> Note.fromArray(new int[] { 1, 2, 3 }));
    }
}
