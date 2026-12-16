package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301828 Number of 7Xn 0..1 arrays with every element equal to 1 or 2 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301828 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301828() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2);
  }
}
