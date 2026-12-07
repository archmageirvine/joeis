package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318089 Number of nX6 0..1 arrays with every element unequal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318089 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318089() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3, 5);
  }
}
