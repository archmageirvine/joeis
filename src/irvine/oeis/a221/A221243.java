package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221243 Number of n X 5 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221243 extends GridOccupancies {

  /** Construct the sequence. */
  public A221243() {
    super(5, HORIZONTAL | DIAGONAL | ANTIDIAGONAL, 9, false);
  }
}
