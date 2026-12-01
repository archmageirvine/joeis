package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301406 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301406 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301406() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 4, 5);
  }
}
