package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221259 Number of 5Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221259 extends GridOccupancies {

  /** Construct the sequence. */
  public A221259() {
    super(5, VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
