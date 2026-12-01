package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302276 Number of n X 6 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302276 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302276() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
