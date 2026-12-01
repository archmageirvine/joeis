package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300505 Number of nX7 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300505 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300505() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
