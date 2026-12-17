package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221197 Number of n X 4 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221197 extends GridOccupancies {

  /** Construct the sequence. */
  public A221197() {
    super(4, HORIZONTAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
