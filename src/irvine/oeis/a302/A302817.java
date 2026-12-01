package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302817 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302817 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302817() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5);
  }
}
