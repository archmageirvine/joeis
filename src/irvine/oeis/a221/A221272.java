package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221272 Number of nX4 arrays of occupancy after each element moves to some king-move neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221272 extends GridOccupancies {

  /** Construct the sequence. */
  public A221272() {
    super(4, KING, 2, true);
  }
}
