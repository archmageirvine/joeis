package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300538 Number of n X 7 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300538 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300538() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
