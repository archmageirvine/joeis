package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317813 Number of nX6 0..1 arrays with every element unequal to 0, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317813 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317813() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3);
  }
}
