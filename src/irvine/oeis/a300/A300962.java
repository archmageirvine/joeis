package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300962 Number of n X 4 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300962 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300962() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 6);
  }
}
