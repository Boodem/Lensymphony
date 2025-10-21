/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.Instrument;

/**
 * Tests unitaires de la classe {@link MusicPiece}.
 *
 * @author Romain Delelis
 * @version 0.1.0
 */
class MusicPieceTest {

    private MusicPiece piece;

    private Staff staff1;
    private Staff staff2;

    @BeforeEach
    void setUp() {
        piece = new MusicPiece(120); // tempo = 120 BPM
        staff1 = new Staff(Instrument.PURE_TONE, new ArrayList<>());
        staff2 = new Staff(Instrument.PURE_TONE, new ArrayList<>());
    }

    @Test
    void testGetTempo() {
        assertEquals(120, piece.getTempo(),
                "Le tempo du morceau devrait être celui défini au constructeur.");
    }

    @Test
    void testAddStaff() {
        piece.addStaff(staff1);
        piece.addStaff(staff2);

        Iterator<Staff> iterator = piece.iterator();
        assertTrue(iterator.hasNext(), "L'itérateur devrait contenir des éléments.");

        Staff first = iterator.next();
        assertEquals(staff1, first, "La première portée ajoutée devrait être la première itérée.");

        Staff second = iterator.next();
        assertEquals(staff2, second, "La deuxième portée ajoutée devrait être la deuxième itérée.");
    }

    @Test
    void testIteratorIsEmptyInitially() {
        MusicPiece emptyPiece = new MusicPiece(90);
        Iterator<Staff> iterator = emptyPiece.iterator();
        assertFalse(iterator.hasNext(),
                "L'itérateur devrait être vide lorsque le morceau ne contient aucune portée.");
    }
}
