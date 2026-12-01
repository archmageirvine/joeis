package irvine.oeis.a326;

import irvine.oeis.KingNeighborArray;

/**
 * A326161 Number of nX4 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A326161 extends KingNeighborArray {

  /** Construct the sequence. */
  public A326161() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 4, 5);
  }
}
