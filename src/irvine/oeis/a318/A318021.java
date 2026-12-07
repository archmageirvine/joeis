package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318021 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318021 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318021() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 4);
  }
}
