package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302525 Number of nX5 0..1 arrays with every element equal to 1, 2, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302525 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302525() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4, 5);
  }
}
