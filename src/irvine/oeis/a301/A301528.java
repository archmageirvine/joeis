package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301528 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301528 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301528() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5, 6);
  }
}
