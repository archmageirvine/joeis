package irvine.oeis.a217;

import irvine.oeis.GridOccupancies;

/**
 * A217271 Number of nX6 arrays of occupancy after each element moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A217271 extends GridOccupancies {

  /** Construct the sequence. */
  public A217271() {
    super(6, HORIZONTAL | VERTICAL, 9, false);
  }
}
