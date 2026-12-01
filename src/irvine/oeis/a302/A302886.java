package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302886 Number of nX5 0..1 arrays with every element equal to 0, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302886 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302886() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5);
  }
}
