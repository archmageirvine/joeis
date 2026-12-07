package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302732 Number of 7Xn 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302732 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302732() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4, 6);
  }
}
