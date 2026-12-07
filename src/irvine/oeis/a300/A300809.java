package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300809 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300809 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300809() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5);
  }
}
