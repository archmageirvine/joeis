package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302824 Number of 6Xn 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302824 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302824() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 4, 5);
  }
}
