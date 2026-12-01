package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302881 Number of 6 X n 0..1 arrays with every element equal to 0, 1, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302881 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302881() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 3, 4, 5);
  }
}
