package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318221 Number of nX7 0..1 arrays with every element unequal to 2, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318221 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318221() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 2, 3, 4, 5);
  }
}
