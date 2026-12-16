package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301883 Number of nX7 0..1 arrays with every element equal to 0, 1 or 3 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301883 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301883() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
