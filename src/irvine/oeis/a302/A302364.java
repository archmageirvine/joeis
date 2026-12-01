package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302364 Number of nX5 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302364 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302364() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
