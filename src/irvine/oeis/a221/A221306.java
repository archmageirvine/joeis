package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221306 Number of nX4 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221306 extends GridOccupancies {

  /** Construct the sequence. */
  public A221306() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 2, true);
  }
}
