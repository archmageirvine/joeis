package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221418 Number of nX7 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221418 extends GridOccupancies {

  /** Construct the sequence. */
  public A221418() {
    super(7, HORIZONTAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
