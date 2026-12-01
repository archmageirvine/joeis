package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318220 Number of nX6 0..1 arrays with every element unequal to 2, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318220 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318220() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 5);
  }
}
