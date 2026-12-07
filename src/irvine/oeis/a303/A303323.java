package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303323 Number of nX6 0..1 arrays with every element equal to 0, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303323 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303323() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 4, 5, 6);
  }
}
