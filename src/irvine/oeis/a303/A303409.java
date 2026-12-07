package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303409 Number of nX7 0..1 arrays with every element equal to 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303409 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303409() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 4, 5, 6);
  }
}
