package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221092 Number of 6Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221092 extends GridOccupancies {

  /** Construct the sequence. */
  public A221092() {
    super(6, VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
