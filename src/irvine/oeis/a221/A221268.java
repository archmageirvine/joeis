package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221268 Number of nX4 arrays of occupancy after each element stays put or moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221268 extends GridOccupancies {

  /** Construct the sequence. */
  public A221268() {
    super(4, KING | STAY, 2, false);
  }
}
