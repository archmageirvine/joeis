package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221199 Number of nX6 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221199 extends GridOccupancies {

  /** Construct the sequence. */
  public A221199() {
    super(6, HORIZONTAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
