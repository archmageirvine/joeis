package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303523 Number of nX6 0..1 arrays with every element equal to 0, 1, 3, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303523 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303523() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 4, 5, 6);
  }
}
