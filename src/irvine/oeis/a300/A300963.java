package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300963 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300963 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300963() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 6);
  }
}
