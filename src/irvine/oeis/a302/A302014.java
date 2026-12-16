package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302014 Number of 7Xn 0..1 arrays with every element equal to 0, 1, 2 or 3 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302014 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302014() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2, 3);
  }
}
