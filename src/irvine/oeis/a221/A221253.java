package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221253 Number of nX6 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221253 extends GridOccupancies {

  /** Construct the sequence. */
  public A221253() {
    super(6, HORIZONTAL | ANTIDIAGONAL, 2, false);
  }
}
