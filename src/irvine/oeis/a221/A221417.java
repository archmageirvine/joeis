package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221417 Number of nX6 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221417 extends GridOccupancies {

  /** Construct the sequence. */
  public A221417() {
    super(6, HORIZONTAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
