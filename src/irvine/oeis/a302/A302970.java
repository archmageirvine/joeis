package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302970 Number of 7Xn 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302970 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302970() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 3, 6);
  }
}
