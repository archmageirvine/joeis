package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221248 Number of 4 X n arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221248 extends GridOccupancies {

  /** Construct the sequence. */
  public A221248() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL, 9, false);
  }
}
