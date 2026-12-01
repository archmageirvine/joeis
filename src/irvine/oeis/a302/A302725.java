package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302725 Number of n X 5 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302725 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302725() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4, 6);
  }
}
