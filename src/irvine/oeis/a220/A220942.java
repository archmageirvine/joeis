package irvine.oeis.a220;

import irvine.oeis.GridOccupancies;

/**
 * A220942 Number of nX5 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220942 extends GridOccupancies {

  /** Construct the sequence. */
  public A220942() {
    super(5, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
