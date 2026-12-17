package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221380 Number of nX6 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221380 extends GridOccupancies {

  /** Construct the sequence. */
  public A221380() {
    super(6, HORIZONTAL | ANTIDIAGONAL, 2, true);
  }
}
