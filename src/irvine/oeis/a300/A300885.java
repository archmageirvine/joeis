package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300885 Number of nX5 0..1 arrays with every element equal to 0, 1, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300885 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300885() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4, 5);
  }
}
