package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221300 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221300 extends GridOccupancies {

  /** Construct the sequence. */
  public A221300() {
    super(5, HORIZONTAL | VERTICAL | STAY, 2, false);
  }
}
