package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221138 Number of n X 7 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221138 extends GridOccupancies {

  /** Construct the sequence. */
  public A221138() {
    super(7, HORIZONTAL | VERTICAL, 2, false);
  }
}
