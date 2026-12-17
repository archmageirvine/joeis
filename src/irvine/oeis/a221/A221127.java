package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221127 Number of 3 X n arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221127 extends GridOccupancies {

  /** Construct the sequence. */
  public A221127() {
    super(3, VERTICAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
