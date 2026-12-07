package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300495 Number of nX5 0..1 arrays with every element equal to 0, 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300495 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300495() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
