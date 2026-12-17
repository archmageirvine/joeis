package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221277 Number of 3 X n arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221277 extends GridOccupancies {

  /** Construct the sequence. */
  public A221277() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL, 2, true);
  }
}
