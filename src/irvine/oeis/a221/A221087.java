package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221087 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A221087 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221087() {
    super(SKEW, 9, false);
  }
}
