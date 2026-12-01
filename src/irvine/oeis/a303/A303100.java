package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303100 Number of n X 6 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303100 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303100() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3, 4, 6);
  }
}
