package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221124 Number of n X 6 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221124 extends GridOccupancies {

  /** Construct the sequence. */
  public A221124() {
    super(6, HORIZONTAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
