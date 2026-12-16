package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302001 Number of 4Xn 0..1 arrays with every element equal to 1, 2 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302001 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302001() {
    super(4, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
