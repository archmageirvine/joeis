package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303244 Number of 4Xn 0..1 arrays with every element equal to 0, 2, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303244 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303244() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 5, 6);
  }
}
