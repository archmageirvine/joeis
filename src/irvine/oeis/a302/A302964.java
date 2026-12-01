package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302964 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302964 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302964() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 6);
  }
}
