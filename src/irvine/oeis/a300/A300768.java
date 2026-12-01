package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300768 Number of nX7 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300768 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300768() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 6);
  }
}
