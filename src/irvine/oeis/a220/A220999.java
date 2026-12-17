package irvine.oeis.a220;

import irvine.oeis.GridOccupancies;

/**
 * A220999 Number of n X 4 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A220999 extends GridOccupancies {

  /** Construct the sequence. */
  public A220999() {
    super(4, HORIZONTAL | VERTICAL | STAY, 9, false);
  }
}
