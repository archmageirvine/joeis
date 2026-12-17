package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221247 Number of 3Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221247 extends GridOccupancies {

  /** Construct the sequence. */
  public A221247() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL, 9, false);
  }
}
