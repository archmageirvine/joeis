package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301399 Number of nX7 0..1 arrays with every element equal to 2, 3, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301399 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301399() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4, 5, 6);
  }
}
