package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221271 Number of nX3 arrays of occupancy after each element moves to some king-move neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221271 extends GridOccupancies {

  /** Construct the sequence. */
  public A221271() {
    super(3, KING, 2, true);
  }
}
