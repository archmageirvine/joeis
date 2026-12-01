package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302430 Number of 5Xn 0..1 arrays with every element equal to 0, 1, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302430 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302430() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 3, 5);
  }
}
