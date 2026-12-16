package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray;

/**
 * A302149 Number of nX7 0..1 arrays with every element equal to 0, 2, 3 or 4 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302149 extends KingNeighborArray {

  /** Construct the sequence. */
  public A302149() {
    super(7, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 2, 3, 4);
  }
}
