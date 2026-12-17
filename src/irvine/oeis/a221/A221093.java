package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221093 Number of 7 X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221093 extends GridOccupancies {

  /** Construct the sequence. */
  public A221093() {
    super(7, VERTICAL | ANTIDIAGONAL, 9, false);
  }
}
