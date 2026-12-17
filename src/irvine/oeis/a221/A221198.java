package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221198 Number of n X 5 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221198 extends GridOccupancies {

  /** Construct the sequence. */
  public A221198() {
    super(5, HORIZONTAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
