package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300471 Number of n X 7 0..1 arrays with every element equal to 0, 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300471 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300471() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3);
  }
}
