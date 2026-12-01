package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317893 Number of nX5 0..1 arrays with every element unequal to 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317893 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317893() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4);
  }
}
