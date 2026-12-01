package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302277 Number of n X 7 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302277 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302277() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
