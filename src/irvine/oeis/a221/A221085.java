package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221085 Number of n X 6 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221085 extends GridOccupancies {

  /** Construct the sequence. */
  public A221085() {
    super(6, HORIZONTAL | ANTIDIAGONAL, 9, false);
  }
}
