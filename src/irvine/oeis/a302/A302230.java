package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302230 Number of 7Xn 0..1 arrays with every element equal to 1, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302230 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302230() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3);
  }
}
