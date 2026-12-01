package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303014 Number of n X 6 0..1 arrays with every element equal to 0, 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303014 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303014() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 6);
  }
}
