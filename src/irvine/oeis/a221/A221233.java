package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221233 Number of n X 5 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221233 extends GridOccupancies {

  /** Construct the sequence. */
  public A221233() {
    super(5, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
