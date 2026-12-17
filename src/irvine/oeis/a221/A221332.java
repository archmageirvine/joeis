package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221332 Number of 5Xn arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221332 extends GridOccupancies {

  /** Construct the sequence. */
  public A221332() {
    super(5, VERTICAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
