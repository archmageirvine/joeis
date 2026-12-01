package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303467 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303467 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303467() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5, 6);
  }
}
