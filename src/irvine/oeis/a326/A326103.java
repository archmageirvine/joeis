package irvine.oeis.a326;

import irvine.oeis.KingNeighborArray;

/**
 * A326103 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A326103 extends KingNeighborArray {

  /** Construct the sequence. */
  public A326103() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 6);
  }
}
