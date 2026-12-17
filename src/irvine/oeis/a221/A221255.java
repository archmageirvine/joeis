package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221255 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221255 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221255() {
    super(SKEW, 2, false);
  }
}
