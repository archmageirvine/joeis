package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303328 Number of 6 X n 0..1 arrays with every element equal to 0, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303328 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303328() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 4, 5, 6);
  }
}
