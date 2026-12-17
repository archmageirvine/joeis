package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221381 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221381 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221381() {
    super(SKEW, 2, true);
  }
}
