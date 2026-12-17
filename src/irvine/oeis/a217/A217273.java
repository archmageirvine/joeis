package irvine.oeis.a217;

import irvine.oeis.GridOccupancyArray;

/**
 * A217273 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A217273 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A217273() {
    super(ORTHOGONAL, 9, false);
  }
}
