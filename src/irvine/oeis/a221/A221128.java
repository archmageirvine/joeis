package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221128 Number of 4 X n arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221128 extends GridOccupancies {

  /** Construct the sequence. */
  public A221128() {
    super(4, VERTICAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
