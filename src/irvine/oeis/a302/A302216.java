package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302216 Number of 6 X n 0..1 arrays with every element equal to 0, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302216 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302216() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3);
  }
}
