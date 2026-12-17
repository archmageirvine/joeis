package irvine.oeis.a217;

import irvine.oeis.GridOccupancies;

/**
 * A217272 Number of nX7 arrays of occupancy after each element moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A217272 extends GridOccupancies {

  /** Construct the sequence. */
  public A217272() {
    super(7, HORIZONTAL | VERTICAL, 9, false);
  }
}
