package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221406 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221406 extends GridOccupancies {

  /** Construct the sequence. */
  public A221406() {
    super(5, HORIZONTAL | VERTICAL | STAY, 2, true);
  }
}
