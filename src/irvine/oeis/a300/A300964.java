package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300964 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300964 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300964() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 6);
  }
}
