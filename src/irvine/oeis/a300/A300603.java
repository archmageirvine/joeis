package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300603 Number of nX6 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300603 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300603() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 5);
  }
}
