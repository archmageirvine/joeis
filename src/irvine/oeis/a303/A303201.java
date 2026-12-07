package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303201 Number of 6Xn 0..1 arrays with every element equal to 0, 1, 3, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303201 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303201() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 3, 5, 6);
  }
}
