package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317821 Number of n X 6 0..1 arrays with every element unequal to 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317821 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317821() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3);
  }
}
