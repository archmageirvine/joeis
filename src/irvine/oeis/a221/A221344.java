package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221344 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221344 extends GridOccupancies {

  /** Construct the sequence. */
  public A221344() {
    super(5, HORIZONTAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
