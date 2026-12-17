package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221254 Number of nX7 arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221254 extends GridOccupancies {

  /** Construct the sequence. */
  public A221254() {
    super(7, HORIZONTAL | ANTIDIAGONAL, 2, false);
  }
}
