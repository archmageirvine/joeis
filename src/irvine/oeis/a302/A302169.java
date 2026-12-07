package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302169 Number of 7Xn 0..1 arrays with every element equal to 0, 1 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302169 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302169() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 3);
  }
}
