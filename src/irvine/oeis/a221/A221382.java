package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221382 Number of 4 X n arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221382 extends GridOccupancies {

  /** Construct the sequence. */
  public A221382() {
    super(4, VERTICAL | ANTIDIAGONAL, 2, true);
  }
}
