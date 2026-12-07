package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303411 Number of 4Xn 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303411 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303411() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, 1, 2, 4, 5, 6);
  }
}
