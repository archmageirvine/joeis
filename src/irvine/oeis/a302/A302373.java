package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302373 Number of 7Xn 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302373 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302373() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 4);
  }
}
