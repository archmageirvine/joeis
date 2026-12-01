package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302731 Number of 6Xn 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302731 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302731() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4, 6);
  }
}
