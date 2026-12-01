package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318014 Number of n X 6 0..1 arrays with every element unequal to 0, 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318014 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318014() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3);
  }
}
