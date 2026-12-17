package irvine.oeis.a220;

import irvine.oeis.GridOccupancyArray;

/**
 * A220943 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220943 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A220943() {
    super(TRIANGULAR, 9, false);
  }
}
