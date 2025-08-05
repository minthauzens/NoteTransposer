package lv.home.note;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record Note(int frequency) {
    public static final int SEMITONES_PER_OCTAVE = 12;
    public static final int MIN_VALUE = toFrequency(-3, 10);
    public static final int MAX_VALUE = toFrequency(5, 1);

    public Note {
        if (frequency < MIN_VALUE || frequency > MAX_VALUE) {
            throw new IllegalArgumentException("Note frequency out of range: " + frequency + ".\n"
                    + "it should be between " + MIN_VALUE + " and " + MAX_VALUE + ".\n"
                    + "For more info read README.md");
        }
    }

    public Note(int octave, int noteNumber) {
        this(new Octave(octave), new NoteNumber(noteNumber));
    }

    public Note(Octave octave, NoteNumber noteNumber) {
        this(toFrequency(octave.value(), noteNumber.value()));
    }

    public Octave getOctave() {
        return new Octave(Math.floorDiv(frequency, SEMITONES_PER_OCTAVE));
    }

    public NoteNumber getNoteNumber() {
        int noteNumber = frequency - getOctave().value() * SEMITONES_PER_OCTAVE + 1;
        return new NoteNumber(noteNumber);
    }

    public Note transpose(int semitones) {
        return new Note(frequency + semitones);
    }

    @JsonCreator
    public static Note fromArray(int[] array) {
        if (array.length != 2)
            throw new IllegalArgumentException("Note array must be [octave, noteNumber]");
        return new Note(array[0], array[1]);
    }

    @JsonValue
    public int[] toArray() {
        return new int[] { getOctave().value(), getNoteNumber().value() };
    }

    @Override
    public String toString() {
        return "[%d,%d]".formatted(getOctave().value(), getNoteNumber().value());
    }

    private static int toFrequency(int octave, int noteNumber) {
        // NoteNumbers are 1-based for display, but internally 0-based, so subtract 1.
        return octave * SEMITONES_PER_OCTAVE + noteNumber - 1;
    }
}

record Octave(int value) {
    Octave(int value) {
        if (value < -3 || value > 5) {
            throw new IllegalArgumentException("Octave out of range: " + value);
        }
        this.value = value;
    }
}

record NoteNumber(int value) {
    NoteNumber(int value) {
        // NoteNumbers are 1-based for display, but internally 0-based, so subtract 1.
        if (value < 1 || value > 12) {
            throw new IllegalArgumentException("NoteNumber out of range: " + value);
        }
        this.value = value;
    }
}
