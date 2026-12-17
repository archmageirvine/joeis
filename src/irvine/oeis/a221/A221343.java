package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221343 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221343 extends GridOccupancies {

  /** Construct the sequence. */
  public A221343() {
    super(4, HORIZONTAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
