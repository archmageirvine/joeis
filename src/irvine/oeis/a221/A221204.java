package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221204 Number of 5Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221204 extends GridOccupancies {

  /** Construct the sequence. */
  public A221204() {
    super(5, VERTICAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
