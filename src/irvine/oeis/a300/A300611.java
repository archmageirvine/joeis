package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300611 Number of nX7 0..1 arrays with every element equal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300611 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300611() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 5);
  }
}
