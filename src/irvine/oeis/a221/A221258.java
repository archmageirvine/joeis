package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221258 Number of 4Xn arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221258 extends GridOccupancies {

  /** Construct the sequence. */
  public A221258() {
    super(4, VERTICAL | ANTIDIAGONAL, 2, false);
  }
}
