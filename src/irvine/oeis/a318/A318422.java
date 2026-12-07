package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318422 Number of nX7 0..1 arrays with every element unequal to 0, 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318422 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318422() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3, 6);
  }
}
