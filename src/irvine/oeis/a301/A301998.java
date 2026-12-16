package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301998 Number of nX7 0..1 arrays with every element equal to 1, 2 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301998 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301998() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
