package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221136 Number of nX5 arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221136 extends GridOccupancies {

  /** Construct the sequence. */
  public A221136() {
    super(5, HORIZONTAL | VERTICAL, 2, false);
  }
}
