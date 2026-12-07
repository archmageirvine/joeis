package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303622 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303622 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303622() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5, 6);
  }
}
