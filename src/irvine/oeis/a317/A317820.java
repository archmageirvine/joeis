package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317820 Number of nX5 0..1 arrays with every element unequal to 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317820 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317820() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3);
  }
}
