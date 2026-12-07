package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302887 Number of nX6 0..1 arrays with every element equal to 0, 2, 3, 4 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302887 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302887() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5);
  }
}
