package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303510 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303510 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303510() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5, 6);
  }
}
