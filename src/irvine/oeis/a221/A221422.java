package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221422 Number of 4Xn arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221422 extends GridOccupancies {

  /** Construct the sequence. */
  public A221422() {
    super(4, VERTICAL | ANTIDIAGONAL | STAY, 2, true);
  }
}
