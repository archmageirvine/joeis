package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221260 Number of 6Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221260 extends GridOccupancies {

  /** Construct the sequence. */
  public A221260() {
    super(6, VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
