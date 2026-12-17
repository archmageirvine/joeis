package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221244 Number of nX6 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221244 extends GridOccupancies {

  /** Construct the sequence. */
  public A221244() {
    super(6, HORIZONTAL | DIAGONAL | ANTIDIAGONAL, 9, false);
  }
}
