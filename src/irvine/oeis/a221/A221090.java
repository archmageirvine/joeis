package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221090 Number of 4Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221090 extends GridOccupancies {

  /** Construct the sequence. */
  public A221090() {
    super(4, VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
