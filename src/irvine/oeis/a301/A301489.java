package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301489 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301489 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301489() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5, 6);
  }
}
