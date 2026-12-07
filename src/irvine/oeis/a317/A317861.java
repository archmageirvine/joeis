package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317861 Number of nX6 0..1 arrays with every element unequal to 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317861 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317861() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4);
  }
}
