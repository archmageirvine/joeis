package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317812 Number of nX5 0..1 arrays with every element unequal to 0, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317812 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317812() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3);
  }
}
