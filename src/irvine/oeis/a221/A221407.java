package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221407 Number of nX6 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221407 extends GridOccupancies {

  /** Construct the sequence. */
  public A221407() {
    super(6, HORIZONTAL | VERTICAL | STAY, 2, true);
  }
}
