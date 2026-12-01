package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318211 Number of nX5 0..1 arrays with every element unequal to 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318211 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318211() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4, 5);
  }
}
