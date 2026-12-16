package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302068 Number of nX7 0..1 arrays with every element equal to 0, 1, 2 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302068 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302068() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1, 2, 4);
  }
}
