package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221202 Number of 3Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221202 extends GridOccupancies {

  /** Construct the sequence. */
  public A221202() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
