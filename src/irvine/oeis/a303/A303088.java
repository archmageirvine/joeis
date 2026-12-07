package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray;

/**
 * A303088 Number of 6Xn 0..1 arrays with every element equal to 0, 2, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303088 extends KingNeighborArray {

  /** Construct the sequence. */
  public A303088() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 2, 3, 4, 6);
  }
}
