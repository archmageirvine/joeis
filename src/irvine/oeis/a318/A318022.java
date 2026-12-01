package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318022 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318022 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318022() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 4);
  }
}
