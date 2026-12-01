package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300679 Number of nX5 0..1 arrays with every element equal to 0, 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300679 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300679() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 6);
  }
}
