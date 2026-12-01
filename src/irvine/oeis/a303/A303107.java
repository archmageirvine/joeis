package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303107 Number of 7Xn 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303107 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303107() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 3, 4, 6);
  }
}
