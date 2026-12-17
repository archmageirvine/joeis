package irvine.oeis.a217;

import irvine.oeis.GridOccupancies;

/**
 * A217270 Number of nX5 arrays of occupancy after each element moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A217270 extends GridOccupancies {

  /** Construct the sequence. */
  public A217270() {
    super(5, HORIZONTAL | VERTICAL, 9, false);
  }
}
