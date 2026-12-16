package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301911 Number of 7Xn 0..1 arrays with every element equal to 0, 2 or 3 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301911 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301911() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
