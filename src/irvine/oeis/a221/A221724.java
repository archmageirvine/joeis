package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221724 Number of 3Xn arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221724 extends GridOccupancies {

  /** Construct the sequence. */
  public A221724() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
