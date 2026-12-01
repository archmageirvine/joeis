package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302458 Number of nX6 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302458 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302458() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 5);
  }
}
