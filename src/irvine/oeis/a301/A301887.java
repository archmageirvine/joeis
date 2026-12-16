package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301887 Number of 4Xn 0..1 arrays with every element equal to 0, 1 or 3 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301887 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301887() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 3);
  }
}
