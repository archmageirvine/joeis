package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300371 Number of nX7 0..1 arrays with every element equal to 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300371 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300371() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3);
  }
}
