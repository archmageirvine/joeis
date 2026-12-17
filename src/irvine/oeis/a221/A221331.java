package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221331 Number of 4 X n arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221331 extends GridOccupancies {

  /** Construct the sequence. */
  public A221331() {
    super(4, VERTICAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
