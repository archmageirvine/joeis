package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300943 Number of nX7 0..1 arrays with every element equal to 0, 1, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300943 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300943() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4, 6);
  }
}
