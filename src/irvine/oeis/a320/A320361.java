package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320361 Number of n X 5 0..1 arrays with every element unequal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320361 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320361() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 6);
  }
}
