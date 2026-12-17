package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221278 Number of 4Xn arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221278 extends GridOccupancies {

  /** Construct the sequence. */
  public A221278() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL, 2, true);
  }
}
