package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221000 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A221000 extends GridOccupancies {

  /** Construct the sequence. */
  public A221000() {
    super(5, HORIZONTAL | VERTICAL | STAY, 9, false);
  }
}
