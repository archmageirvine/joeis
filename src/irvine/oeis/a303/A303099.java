package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303099 Number of nX5 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303099 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303099() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3, 4, 6);
  }
}
