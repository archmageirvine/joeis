package irvine.oeis.a220;

import irvine.oeis.GridOccupancies;

/**
 * A220940 Number of nX3 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220940 extends GridOccupancies {

  /** Construct the sequence. */
  public A220940() {
    super(3, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
