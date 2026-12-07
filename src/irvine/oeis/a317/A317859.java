package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317859 Number of nX4 0..1 arrays with every element unequal to 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317859 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317859() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4);
  }
}
