package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301955 Number of 6Xn 0..1 arrays with every element equal to 1, 2 or 3 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301955 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301955() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 3);
  }
}
