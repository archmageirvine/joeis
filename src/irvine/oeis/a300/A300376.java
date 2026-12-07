package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300376 Number of nX4 0..1 arrays with every element equal to 0, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300376 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300376() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
