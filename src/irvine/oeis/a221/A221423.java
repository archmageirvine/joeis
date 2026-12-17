package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221423 Number of 5 X n arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221423 extends GridOccupancies {

  /** Construct the sequence. */
  public A221423() {
    super(5, VERTICAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
