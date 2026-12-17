package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221729 Number of 3Xn arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221729 extends GridOccupancies {

  /** Construct the sequence. */
  public A221729() {
    super(3, VERTICAL | DIAGONAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
