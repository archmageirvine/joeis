package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221725 Number of 4Xn arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221725 extends GridOccupancies {

  /** Construct the sequence. */
  public A221725() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
