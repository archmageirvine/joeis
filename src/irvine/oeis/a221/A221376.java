package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221376 Number of n X 4 arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221376 extends GridOccupancies {

  /** Construct the sequence. */
  public A221376() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
