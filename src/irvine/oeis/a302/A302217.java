package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302217 Number of 7Xn 0..1 arrays with every element equal to 0, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302217 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302217() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3);
  }
}
