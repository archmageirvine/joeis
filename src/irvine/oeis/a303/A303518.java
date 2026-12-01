package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303518 Number of 7Xn 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303518 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303518() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 4, 5, 6);
  }
}
