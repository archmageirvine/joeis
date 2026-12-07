package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301358 Number of nX5 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301358 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301358() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4, 5, 6);
  }
}
