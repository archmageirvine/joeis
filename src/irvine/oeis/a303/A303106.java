package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303106 Number of 6Xn 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303106 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303106() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3, 4, 6);
  }
}
