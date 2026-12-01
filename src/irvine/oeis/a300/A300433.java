package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300433 Number of nX6 0..1 arrays with every element equal to 1, 2 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300433 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300433() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 4);
  }
}
