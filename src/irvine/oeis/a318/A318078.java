package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318078 Number of nX4 0..1 arrays with every element unequal to 0, 1, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318078 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318078() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 5);
  }
}
