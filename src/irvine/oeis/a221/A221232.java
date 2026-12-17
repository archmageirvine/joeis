package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221232 Number of nX4 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221232 extends GridOccupancies {

  /** Construct the sequence. */
  public A221232() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
