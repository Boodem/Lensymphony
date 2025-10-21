/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Représente un morceau complet composé de plusieurs portées et d’un tempo.
 *
 * Cette classe implémente le patron de conception Itérateur afin de pouvoir
 * parcourir les différentes portées d’un morceau.
 *
 * @author Ninon Lefebvre
 * @version 0.1.0
 */
public class MusicPiece implements Iterable<Staff> {

    /**
     * Le tempo du morceau (en battements par minute, BPM).
     */
    private final int tempo;

    /**
     * La liste des portées qui composent le morceau.
     */
    private final List<Staff> staffs;

    /**
     * Crée une nouvelle instance de {@code MusicPiece} avec le tempo spécifié.
     *
     * @param tempo Le tempo du morceau (en BPM).
     */
    public MusicPiece(int tempo) {
        this.tempo = tempo;
        this.staffs = new ArrayList<>();
    }

    /**
     * Ajoute une portée au morceau.
     *
     * @param staff La {@link Staff} à ajouter.
     */
    public void addStaff(Staff staff) {
        staffs.add(staff);
    }

    /**
     * Retourne le tempo du morceau.
     *
     * @return Le tempo (en BPM).
     */
    public int getTempo() {
        return tempo;
    }

    /**
     * Retourne un itérateur permettant de parcourir les portées du morceau.
     *
     * @return Un {@link Iterator} sur les {@link Staff}.
     */
    @Override
    public Iterator<Staff> iterator() {
        return staffs.iterator();
    }
}
