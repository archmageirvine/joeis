package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303468 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303468 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303468() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5, 6);
  }
}
