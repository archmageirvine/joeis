package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221203 Number of 4 X n arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221203 extends GridOccupancies {

  /** Construct the sequence. */
  public A221203() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL, 2, false);
  }
}
