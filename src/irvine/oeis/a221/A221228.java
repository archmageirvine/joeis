package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221228 Number of nX4 arrays of occupancy after each element moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221228 extends GridOccupancies {

  /** Construct the sequence. */
  public A221228() {
    super(4, KING, 2, false);
  }
}
