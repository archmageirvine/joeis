package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302004 Number of 7Xn 0..1 arrays with every element equal to 1, 2 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302004 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302004() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
