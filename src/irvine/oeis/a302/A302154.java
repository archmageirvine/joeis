package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302154 Number of 6Xn 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302154 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302154() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
