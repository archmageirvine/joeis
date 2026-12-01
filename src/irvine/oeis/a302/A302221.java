package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302221 Number of n X 5 0..1 arrays with every element equal to 1, 2 or 3 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302221 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302221() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 2, 3);
  }
}
