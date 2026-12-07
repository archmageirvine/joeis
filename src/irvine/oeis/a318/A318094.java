package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318094 Number of nX4 0..1 arrays with every element unequal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318094 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318094() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3, 5);
  }
}
