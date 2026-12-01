package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303015 Number of nX7 0..1 arrays with every element equal to 0, 1, 2, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303015 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303015() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 6);
  }
}
