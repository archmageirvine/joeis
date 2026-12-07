package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302211 Number of n X 7 0..1 arrays with every element equal to 0, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302211 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302211() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
