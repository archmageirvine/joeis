package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302969 Number of 6Xn 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302969 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302969() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, 0, 1, 2, 3, 6);
  }
}
