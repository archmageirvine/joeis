package irvine.oeis.a320;

import irvine.oeis.KingNeighborArray;

/**
 * A320405 Number of nX4 0..1 arrays with every element unequal to 0, 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A320405 extends KingNeighborArray {

  /** Construct the sequence. */
  public A320405() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 4, 5);
  }
}
