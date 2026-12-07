package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302952 Number of nX7 0..1 arrays with every element equal to 1, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302952 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302952() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3, 4, 5);
  }
}
