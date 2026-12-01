package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303195 Number of nX6 0..1 arrays with every element equal to 0, 1, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303195 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303195() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 5, 6);
  }
}
