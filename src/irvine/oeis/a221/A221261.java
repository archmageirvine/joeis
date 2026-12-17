package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221261 Number of 7Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221261 extends GridOccupancies {

  /** Construct the sequence. */
  public A221261() {
    super(7, VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
