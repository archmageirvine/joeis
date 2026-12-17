package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221267 Number of nX3 arrays of occupancy after each element stays put or moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221267 extends GridOccupancies {

  /** Construct the sequence. */
  public A221267() {
    super(3, KING | STAY, 2, false);
  }
}
