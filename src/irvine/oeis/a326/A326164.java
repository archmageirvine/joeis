package irvine.oeis.a326;

import irvine.oeis.KingNeighborArray;

/**
 * A326164 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A326164 extends KingNeighborArray {

  /** Construct the sequence. */
  public A326164() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 4, 5);
  }
}
