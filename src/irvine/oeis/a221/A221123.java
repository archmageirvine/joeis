package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221123 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221123 extends GridOccupancies {

  /** Construct the sequence. */
  public A221123() {
    super(5, HORIZONTAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
