package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303455 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303455 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303455() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 4, 6);
  }
}
