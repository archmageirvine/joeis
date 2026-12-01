package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302673 Number of 7Xn 0..1 arrays with every element equal to 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302673 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302673() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3, 6);
  }
}
