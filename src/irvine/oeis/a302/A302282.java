package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302282 Number of 5 X n 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302282 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302282() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4);
  }
}
