package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221137 Number of nX6 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221137 extends GridOccupancies {

  /** Construct the sequence. */
  public A221137() {
    super(6, HORIZONTAL | VERTICAL, 2, false);
  }
}
