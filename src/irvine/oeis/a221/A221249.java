package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221249 Number of 5Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221249 extends GridOccupancies {

  /** Construct the sequence. */
  public A221249() {
    super(5, VERTICAL | DIAGONAL | ANTIDIAGONAL, 9, false);
  }
}
