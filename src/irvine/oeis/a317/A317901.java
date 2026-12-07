package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317901 Number of nX7 0..1 arrays with every element unequal to 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317901 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317901() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 6);
  }
}
