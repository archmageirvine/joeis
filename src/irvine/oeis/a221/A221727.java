package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221727 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221727 extends GridOccupancies {

  /** Construct the sequence. */
  public A221727() {
    super(4, HORIZONTAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
