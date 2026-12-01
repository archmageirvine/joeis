package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300604 Number of nX7 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300604 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300604() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 5);
  }
}
