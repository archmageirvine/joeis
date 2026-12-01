package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317740 Number of nX7 0..1 arrays with every element unequal to 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317740 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317740() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3);
  }
}
