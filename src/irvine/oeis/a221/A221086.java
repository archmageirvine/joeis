package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221086 Number of nX7 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221086 extends GridOccupancies {

  /** Construct the sequence. */
  public A221086() {
    super(7, HORIZONTAL | ANTIDIAGONAL, 9, false);
  }
}
