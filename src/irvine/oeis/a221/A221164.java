package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221164 Number of nX4 arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221164 extends GridOccupancies {

  /** Construct the sequence. */
  public A221164() {
    super(4, HORIZONTAL | VERTICAL | ANTIDIAGONAL | STAY, 9, false);
  }
}
