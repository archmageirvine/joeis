package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300808 Number of nX5 0..1 arrays with every element equal to 0, 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300808 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300808() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 5);
  }
}
