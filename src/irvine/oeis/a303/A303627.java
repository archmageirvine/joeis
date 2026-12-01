package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303627 Number of 5Xn 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303627 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303627() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 4, 5, 6);
  }
}
