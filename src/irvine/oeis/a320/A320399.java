package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320399 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320399 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320399() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3, 5);
  }
}
