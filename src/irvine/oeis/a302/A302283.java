package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302283 Number of 6 X n 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302283 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302283() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4);
  }
}
