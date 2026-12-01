package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302308 Number of n X 7 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302308 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302308() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
