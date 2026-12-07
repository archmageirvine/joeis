package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320362 Number of nX6 0..1 arrays with every element unequal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320362 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320362() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 6);
  }
}
