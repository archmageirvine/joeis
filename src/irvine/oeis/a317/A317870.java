package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317870 Number of nX7 0..1 arrays with every element unequal to 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317870 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317870() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 5);
  }
}
