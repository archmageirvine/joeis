package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300609 Number of nX5 0..1 arrays with every element equal to 1, 2, 3 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300609 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300609() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, 1, 2, 3, 5);
  }
}
