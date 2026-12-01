package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300773 Number of nX5 0..1 arrays with every element equal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300773 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300773() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4, 6);
  }
}
