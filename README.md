# LenSymphony - A simple music synthesizer library developed in Lens

This project provides a *Java* library for representing and synthesizing
musical pieces.
It allows users to define musical notes, silences, and staffs, and to
synthesize the sound of a complete musical piece using virtual instruments.

## Overview

This library is composed of the following classes:

```plantuml
hide empty members

' -------------------- '
' Note representations '
' -------------------- '

enum NoteValue {
    + {static} WHOLE
    + {static} HALF
    + {static} QUARTER
    + {static} EIGHTH
    + {static} SIXTEENTH
    + {static} THIRTY_SECOND
    + {static} SIXTY_FOURTH
    + {static} ONE_HUNDRED_TWENTY_EIGHTH
    + {static} TWO_HUNDRED_FIFTY_SIXTH
    - fractionOfWhole
    - type

    ~ NoteValue(fractionOfWhole: double, type: String)
    + duration(tempo: int): int
    + {static} fromString(type: String): NoteValue
}

enum PitchClass {
    + {static} C
    + {static} C_SHARP_D_FLAT
    + {static} D
    + {static} D_SHARP_E_FLAT
    + {static} E
    + {static} F
    + {static} F_SHARP_G_FLAT
    + {static} G
    + {static} G_SHARP_A_FLAT
    + {static} A
    + {static} A_SHARP_B_FLAT
    + {static} B

    + {static} fromName(name: String): PitchClass
}

class NotePitch {
    - {static} NB_OCTAVES: int
    - {static} NOTE_PITCHES: Map<PitchClass, NotePitch[]>
    - pitchClass: PitchClass
    - octave: int
    - frequency: double

    - NotePitch(pitchClass: PitchClass, octave: int, frequency: double)
    + {static} of(pitchClass: PitchClass, octave: int): NotePitch
    + {static} of(pitchClass: PitchClass, octave: int, alteration: int): NotePitch
    + alter(alteration: int): NotePitch
    + flat(): NotePitch
    + sharp(): NotePitch
    + frequency(): double
}

interface Note {
    + {abstract} getFrequency(): double
    + {abstract} getDuration(tempo: int): int
}

interface AbstractNoteFactory {
    + {abstract} createRest(value: NoteValue): Note
    + {abstract} createNote(pitch: NotePitch, value: NoteValue): Note
    + {abstract} createDottedNote(note: Note): Note
    + {abstract} createFermataOn(note: Note): Note
    + {abstract} createTiedNotes(notes: Note[]): Note
    + {abstract} createTiedNotes(notes: List<Note>): Note
}

class DottedNote {
    - baseNote: Note
    + DottedNote(baseNote: Note)
    + getFrequency(): double
    + getDuration(tempo: int): int
}


class NoteFactory{
    - INSTANCE: NoteFactory
    - NoteFactory()
    + getInstance(): NoteFactory
    +  createRest(value: NoteValue): Note
    +  createNote(pitch: NotePitch, value: NoteValue): Note
    +  createDottedNote(note: Note): null
    +  createFermataOn(note: Note): null
    +  createTiedNotes(notes: Note[]): null
    +  createTiedNotes(notes: List<Note>): null
}
class Rest implements Note {
    - value: NoteValue

    + Rest(value: NoteValue)
    + getFrequency(): double
    + getDuration(tempo: int): int
    + getValue(): NoteValue
    + toString(): String
}
class ImplementNote implements Note {
    - notePitch: NotePitch
    - noteValue: NoteValue

    + ImplementNote(notePitch: NotePitch, noteValue: NoteValue)
    + getFrequency(): double
    + getDuration(tempo: int): int
}

class TiedNote implements Note {
 - tiedNotes: List<Note>
 
 +TiedNote(tiedNotes: List<Note>)
 + getFrequency(): double
 + getDuration(tempo: int): int
 
}

class Staff {
    - instrument: Instrument
    - notes: List<Note>

    + Staff(instrument: Instrument, notes: ArrayList<Note>)
    + getInstrument(): Instrument
    + addNote(note: Note): void
    + iterator(): Iterator<Note>
}

interface Staff {
}

class MusicPiece {
    - tempo: int
    - staffs: List<Staff>
    + MusicPiece(tempo: int)
    + addStaff(staff: Staff): void
    + getTempo(): int
    + iterator(): Iterator<Staff>
}


class FermataOn implements Note {
        -note : Note
        -FERMATA_MULTIPLIER : double = 1.8
        +FermataOn(note : Note)
        +getFrequency() : double
        +getDuration(tempo : int) : int
}

Note <|.. FermataOn
FermataOn --> Note

MusicPiece ..|> Iterable
MusicPiece "1" o-- "*" Staff


Staff --> Instrument
Staff --> Note
Staff ..|> Iterable




ImplementNote ..|> Note
ImplementNote --> NotePitch
ImplementNote --> NoteValue
Rest ..|> Note
NotePitch o-- PitchClass
AbstractNoteFactory --> Note : << creates >>
NoteFactory <|.. AbstractNoteFactory

DottedNote ..|> Note
DottedNote *-- Note

TiedNote ..|> Note
TiedNote *-- Note

' ------- '
' Parsing '
' ------- '

class MusicXMLSaxParser {
    + MusicXMLSaxParser(noteFactory: AbstractNoteFactory)
    + getTempo(): int
    + getParts(): Map<String,List<Note>>
    + getNotes(partId: String): List<Note>
}

MusicXMLSaxParser --> AbstractNoteFactory : << uses >>

' --------------- '
' Sound synthesis '
' --------------- '

interface NoteSynthesizer {
    + {static} SAMPLE_RATE: int
    + {abstract} synthesize(note: Note, tempo: int, volume: double): double[]
}

interface MusicSynthesizer {
    + {abstract} synthesize(): void
    + {abstract} getSamples(): double[]
    + {abstract} getAudioData(): byte[]
    + {abstract} play(): void
    + {abstract} save(filename: String): void
}

class SimpleMusicSynthesizer implements MusicSynthesizer {
    - {static} DEFAULT_VOLUME: double
    - notes: Iterable<Note>
    - synthesizer: NoteSynthesizer
    - tempo: int
    - samples: double[]

    + SimpleMusicSynthesizer(tempo: int, notes: Iterable<Note>, synthetizer: NoteSynthesizer)
    + synthesize(): void
    + getSamples(): double[]
}

class PureToneSynthesizer {
    - INSTANCE: PureToneSynthesizer
    - PureToneSynthesizer()
    + getInstance(): PureToneSynthesizer
    +synthesize(note: Note, tempo: int, volume: double): double[]
}

enum Instrument {
    + PURE_TONE
    + CYMBA
    + BASS_DRUM
    + TRIANGLE
    + XYLOPHONE
    + SNARE_DRUM
    + TIMPANI
    + SYNTH_PAD
    + VIOLIN
    + GUITAR
    + PIANO
    + FLUTE
    + CELESTA
    + BASS_GUITAR
    + PIPE_ORGAN
    + VIBRAPHONE
    - synthesizer: NoteSynthesizer
    + getSynthesizer(): NoteSynthesizer
}

class HarmonicNote implements NoteSynthesizer {
    - baseSynth : NoteSynthesizer
    - numHarmonics : int

    + HarmonicNote(baseSynth: NoteSynthesizer, numHarmonics: int)
    + synthesize(note: Note, tempo: int, volume: double) : double[]
}

class SimultaneousVoice implements MusicSynthesizer {
    - voices: List<MusicSynthesizer>
    + SimultaneousVoice()
    + addVoice(voice: MusicSynthesizer): void
    + synthesize(): void
    + getSamples(): double[]
    + getAudioData(): byte[]
    + play(): void
    + save(filename: String): void
    + {static} createCompositeFromPiece(piece: MusicPiece): SimultaneousVoice
}

class ADSRDecorator {
    -double attack
    -double decay
    -double sustain
    -double release
    +ADSRDecorator(NoteSynthesizer baseSynth, double attackTime, double decayTime, double sustainLevel, double releaseTime)
    +double[] synthesize(Note note, int tempo, double volume)
}
abstract class AbstractSynthesizerDecorator {
    - baseSynth: NoteSynthesizer
    + AbstractSynthesizerDecorator(baseSynth: NoteSynthesizer)
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class ComplexHarmonicNote {
    - numHarmonics: int
    - harmonicFunction: IntUnaryOperator
    - amplitudeFunction: BiFunction<Integer, Double, Double>
    + ComplexHarmonicNote(baseSynth: NoteSynthesizer, numHarmonics: int, harmonicFunction: IntUnaryOperator, amplitudeFunction: BiFunction<Integer, Double, Double>)
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class VibratoDecorator {
    - p: double
    - v: double
    + VibratoDecorator(baseSynth: NoteSynthesizer, p: double, v: double)
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class Cymbal {
    -static final NoteSynthesizer INSTANCE
    -Random random
    -Cymbal()
    +static NoteSynthesizer getInstance()
    +double[] synthesize(Note note, int tempo, double volume)
}

class BassDrum {
    -static final NoteSynthesizer INSTANCE
    -BassDrum()
    +static NoteSynthesizer getInstance()
    +double[] synthesize(Note note, int tempo, double volume)
}

class Triangle {
    - INSTANCE: NoteSynthesizer
    - Triangle()
    + getInstance(): NoteSynthesizer
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

Triangle ..|> NoteSynthesizer
BassDrum ..|> NoteSynthesizer
Cymbal ..|> NoteSynthesizer

ComplexHarmonicNote ..|> AbstractSynthesizerDecorator
VibratoDecorator ..|> AbstractSynthesizerDecorator
AbstractSynthesizerDecorator <|-- ADSRDecorator
ADSRDecorator --> Note : utilise


HarmonicNote --> Note : uses
HarmonicNote --> NoteSynthesizer : decorates

Instrument --> NoteSynthesizer


PureToneSynthesizer ..|> NoteSynthesizer
SimpleMusicSynthesizer o-- "*" Note
SimpleMusicSynthesizer o-- "1" NoteSynthesizer

class TimpaniSynthesizer implements NoteSynthesizer {
    - INSTANCE: NoteSynthesizer
    - TimpaniSynthesizer()
    + static getInstance(): NoteSynthesizer
    + synthesize(note: Note, tempo: int, volume: double): double[]
}
TimpaniSynthesizer ..|> NoteSynthesizer

class SnareDrumSynthesizer {
    - static SnareDrumSynthesizer instance
    - Random random
    + static getInstance(): SnareDrumSynthesizer
    + synthesize(Note, int, double): double[]
}

class XylophoneSynthesizer {
    - static XylophoneSynthesizer instance
    - Random random
    - static final int NUM_HARMONICS
    + static getInstance(): XylophoneSynthesizer
    + synthesize(Note, int, double): double[]
}

NoteSynthesizer <|.. SnareDrumSynthesizer
NoteSynthesizer <|.. XylophoneSynthesizer

class VolumeDecorator {
    -volumeMultiplier: double
    +VolumeDecorator(decoratedSynthesizer: NoteSynthesizer, volumeMultiplier: double)
    +synthesize(note: Note, tempo: int, volume: double): double[]
}

AbstractSynthesizerDecorator <|-- VolumeDecorator

' ------------ '
' Main classes '
' ------------ '

class Example {
    - {static} noteFactory: AbstractNoteFactory
    - {static} noteSynthesizer: NoteSynthesizer
    + {static} main(args: String[]): void
}

class LenSymphony {
    - {static} noteFactory: AbstractNoteFactory
    + {static} start(inputFile: String, outputFile: String, play: boolean, voices: Map<String,String>): void
}

class LenSymphonyCLI {
    - inputFile: String
    - outputFile: String
    - play: boolean
    - voices: String[]
    + run(): void
    + main(args: String[]): void
}

LenSymphony --> AbstractNoteFactory : << uses >>
LenSymphony --> MusicXMLSaxParser : << uses >>
LenSymphony --> NoteSynthesizer : << uses >>
LenSymphonyCLI --> LenSymphony : << uses >>
LenSymphonyCLI --> CommandLine : << uses >>
```

## Feature list

| Features                                               | Design Pattern(s) (?)       | Author(s) |
|--------------------------------------------------------|-----------------------------|-----------|
| Representation of a note's pitch (name + octave)       |                             |           |
| Representation of a note/silence value                 |                             |Ailyas - Romain           |
| Representation of a musical note                       |                             |Ailyas           |
| Representation of a silence                            |                             |Romain           |
| Representation of a point on a note                    |        décorateur                     |Mathys          |
| Representation of a tie between notes                  |        composite                     | Ailyas          |
| Representation of a staff                              |       itérateur                      |Ninon           |
| Traversal of notes/silences in a staff                 |                             |           |
| Representation of a musical piece                      |       itérateur                      | Romain          |
| Creation of musical elements (notes, silences)         |       singleton                      | Mathys          |
| Generation of the "pure" sound for a note              |       singleton                      |Ninon           |
| Addition of harmonics to the sound of a note           |       décorateur                      |Romain           |
| Application of an ADSR envelope to the sound of a note |          decorator                   |     Mathys      |
| Application of a vibrato to the sound of a note        |            decorator                 |    Ninon       |
| Addition of random noise to the sound of a note        |               decorator              |    Ailyas       |
| Synthesis of the bass drum sound                       |          stratégie - singleton                   |   Mathys        |
| Synthesis of the snare drum sound                      |        stratégie - singleton                      |  Romain         |
| Synthesis of the cymbal sound                          |        stratégie - singleton                      |  Mathys         |
| Synthesis of the triangle sound                        |        stratégie - singleton                      |  Ninon         |
| Synthesis of the timpani sound                         |        stratégie - singleton                      |Ailyas           |
| Synthesis of the xylophone sound                       |        stratégie - singleton                      | Romain          |
| Definition of virtual instruments                      |                             |  Mathys - Ninon        |
| Synthesis of the ensemble piece sound                  |                             |           |
| Command line management                                |                             |           |

## Team

This project has been developed by:

- Ninon Lefebvre
- Romain Delelis
- Mathys Gaspard
- Ailyas Filali
