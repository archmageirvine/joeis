package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302476 Number of 6Xn 0..1 arrays with every element equal to 1, 2, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302476 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302476() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3, 5);
  }
}
