package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317900 Number of nX6 0..1 arrays with every element unequal to 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317900 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317900() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 6);
  }
}
