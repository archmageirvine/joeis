package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300878 Number of n X 5 0..1 arrays with every element equal to 0, 1, 2, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300878 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300878() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5);
  }
}
