package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301398 Number of nX6 0..1 arrays with every element equal to 2, 3, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301398 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301398() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4, 5, 6);
  }
}
