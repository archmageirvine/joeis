package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303196 Number of n X 7 0..1 arrays with every element equal to 0, 1, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303196 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303196() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 5, 6);
  }
}
