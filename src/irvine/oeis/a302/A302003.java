package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302003 Number of 6Xn 0..1 arrays with every element equal to 1, 2 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302003 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302003() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
