package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302892 Number of 5 X n 0..1 arrays with every element equal to 0, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302892 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302892() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 4, 5);
  }
}
