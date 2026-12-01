package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302726 Number of nX6 0..1 arrays with every element equal to 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302726 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302726() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4, 6);
  }
}
