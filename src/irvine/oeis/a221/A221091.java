package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221091 Number of 5Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221091 extends GridOccupancies {

  /** Construct the sequence. */
  public A221091() {
    super(5, VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
