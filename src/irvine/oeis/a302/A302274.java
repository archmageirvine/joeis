package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302274 Number of n X 4 0..1 arrays with every element equal to 1, 2 or 4 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302274 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302274() {
    super(4, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
