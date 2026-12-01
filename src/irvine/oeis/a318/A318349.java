package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318349 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318349 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318349() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 6);
  }
}
