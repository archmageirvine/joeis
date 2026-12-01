package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300928 Number of nX6 0..1 arrays with every element equal to 1, 2, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300928 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300928() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 4, 5);
  }
}
