package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302963 Number of nX6 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302963 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302963() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 6);
  }
}
