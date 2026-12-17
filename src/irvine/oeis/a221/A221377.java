package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221377 Number of n X 5 arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221377 extends GridOccupancies {

  /** Construct the sequence. */
  public A221377() {
    super(5, HORIZONTAL | VERTICAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
