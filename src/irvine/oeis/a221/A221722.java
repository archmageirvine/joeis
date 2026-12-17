package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221722 Number of n X 4 arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221722 extends GridOccupancies {

  /** Construct the sequence. */
  public A221722() {
    super(4, HORIZONTAL | DIAGONAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
