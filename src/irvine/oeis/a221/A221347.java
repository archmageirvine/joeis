package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221347 Number of 4Xn arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221347 extends GridOccupancies {

  /** Construct the sequence. */
  public A221347() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
