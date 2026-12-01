package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300877 Number of nX4 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300877 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300877() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5);
  }
}
