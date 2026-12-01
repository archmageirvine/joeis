package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303413 Number of 6Xn 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303413 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303413() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4, 5, 6);
  }
}
