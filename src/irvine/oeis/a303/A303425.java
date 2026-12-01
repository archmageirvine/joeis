package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303425 Number of 6 X n 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303425 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303425() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 3, 4, 5);
  }
}
