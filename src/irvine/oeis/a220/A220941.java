package irvine.oeis.a220;

import irvine.oeis.GridOccupancies;

/**
 * A220941 Number of n X 4 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220941 extends GridOccupancies {

  /** Construct the sequence. */
  public A220941() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
