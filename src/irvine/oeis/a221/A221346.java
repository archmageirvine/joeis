package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221346 Number of 3Xn arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221346 extends GridOccupancies {

  /** Construct the sequence. */
  public A221346() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
