package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318097 Number of nX7 0..1 arrays with every element unequal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318097 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318097() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3, 5);
  }
}
