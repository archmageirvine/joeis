package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318081 Number of nX7 0..1 arrays with every element unequal to 0, 1, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318081 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318081() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 5);
  }
}
