package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300502 Number of nX4 0..1 arrays with every element equal to 0, 1, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300502 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300502() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 3, 4);
  }
}
