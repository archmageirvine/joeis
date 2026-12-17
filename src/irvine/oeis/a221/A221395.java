package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221395 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221395 extends GridOccupancies {

  /** Construct the sequence. */
  public A221395() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
