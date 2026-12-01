package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318096 Number of n X 6 0..1 arrays with every element unequal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318096 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318096() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3, 5);
  }
}
