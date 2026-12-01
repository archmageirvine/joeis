package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301441 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301441 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301441() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 4, 6);
  }
}
