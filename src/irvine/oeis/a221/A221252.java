package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221252 Number of nX5 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221252 extends GridOccupancies {

  /** Construct the sequence. */
  public A221252() {
    super(5, HORIZONTAL | ANTIDIAGONAL, 2, false);
  }
}
