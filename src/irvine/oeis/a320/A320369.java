package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320369 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320369 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320369() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3, 4);
  }
}
