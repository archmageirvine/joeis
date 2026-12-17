package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221135 Number of nX4 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221135 extends GridOccupancies {

  /** Construct the sequence. */
  public A221135() {
    super(4, HORIZONTAL | VERTICAL, 2, false);
  }
}
