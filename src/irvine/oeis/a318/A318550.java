package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318550 Number of nX6 0..1 arrays with every element unequal to 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318550 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318550() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4, 6);
  }
}
