package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320401 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320401 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320401() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3, 5);
  }
}
