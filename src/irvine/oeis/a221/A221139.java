package irvine.oeis.a221;

import irvine.oeis.GridOccupancyArray;

/**
 * A221139 T(n,k) = number of n X k arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221139 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221139() {
    super(ORTHOGONAL, 2, false);
  }
}
