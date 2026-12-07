package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302228 Number of 5Xn 0..1 arrays with every element equal to 1, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302228 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302228() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3);
  }
}
