package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221307 Number of nX5 arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221307 extends GridOccupancies {

  /** Construct the sequence. */
  public A221307() {
    super(5, HORIZONTAL | VERTICAL | ANTIDIAGONAL, 2, true);
  }
}
