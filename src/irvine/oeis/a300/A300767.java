package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300767 Number of nX6 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300767 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300767() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 6);
  }
}
