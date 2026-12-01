package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318015 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318015 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318015() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 2, 3);
  }
}
