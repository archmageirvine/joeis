package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317814 Number of n X 7 0..1 arrays with every element unequal to 0, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317814 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317814() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3);
  }
}
