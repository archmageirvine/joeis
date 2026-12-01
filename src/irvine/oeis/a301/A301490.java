package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301490 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301490 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301490() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5, 6);
  }
}
