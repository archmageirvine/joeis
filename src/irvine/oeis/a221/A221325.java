package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221325 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221325 extends GridOccupancies {

  /** Construct the sequence. */
  public A221325() {
    super(5, HORIZONTAL | ANTIDIAGONAL | STAY, 2, false);
  }
}
