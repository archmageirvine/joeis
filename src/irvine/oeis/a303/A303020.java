package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303020 Number of 6Xn 0..1 arrays with every element equal to 0, 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303020 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303020() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 4, 6);
  }
}
