package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302530 Number of 4Xn 0..1 arrays with every element equal to 1, 2, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302530 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302530() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4, 5);
  }
}
