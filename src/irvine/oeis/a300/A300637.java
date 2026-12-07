package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300637 Number of nX6 0..1 arrays with every element equal to 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300637 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300637() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 5);
  }
}
