package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221730 Number of 4 X n arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221730 extends GridOccupancies {

  /** Construct the sequence. */
  public A221730() {
    super(4, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
