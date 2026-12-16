package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301840 Number of nX7 0..1 arrays with every element equal to 0, 1 or 2 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301840 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301840() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
