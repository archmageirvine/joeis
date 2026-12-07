package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303181 Number of n X 7 0..1 arrays with every element equal to 0, 1, 2, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303181 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303181() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 5, 6);
  }
}
