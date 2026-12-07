package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302326 Number of 5Xn 0..1 arrays with every element equal to 0, 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302326 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302326() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 4);
  }
}
