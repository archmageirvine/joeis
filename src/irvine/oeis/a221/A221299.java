package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221299 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221299 extends GridOccupancies {

  /** Construct the sequence. */
  public A221299() {
    super(4, HORIZONTAL | VERTICAL | STAY, 2, false);
  }
}
