package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302378 Number of nX5 0..1 arrays with every element equal to 1, 2, 3 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302378 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302378() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3, 4);
  }
}
