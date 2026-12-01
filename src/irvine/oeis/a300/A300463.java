package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300463 Number of nX6 0..1 arrays with every element equal to 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300463 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300463() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4);
  }
}
