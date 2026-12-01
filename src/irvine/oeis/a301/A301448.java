package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301448 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301448 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301448() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5, 6);
  }
}
