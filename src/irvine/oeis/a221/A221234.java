package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221234 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221234 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221234() {
    super(TRIANGULAR, 2, false);
  }
}
