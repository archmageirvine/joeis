package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray;

/**
 * A317822 Number of nX7 0..1 arrays with every element unequal to 1, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317822 extends KingNeighborArray {

  /** Construct the sequence. */
  public A317822() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3);
  }
}
