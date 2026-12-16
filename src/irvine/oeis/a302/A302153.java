package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302153 Number of 5Xn 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302153 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302153() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
