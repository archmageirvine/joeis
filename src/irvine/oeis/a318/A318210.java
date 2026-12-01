package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318210 Number of nX4 0..1 arrays with every element unequal to 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318210 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318210() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 4, 5);
  }
}
