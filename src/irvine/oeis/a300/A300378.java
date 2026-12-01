package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300378 Number of nX6 0..1 arrays with every element equal to 0, 2 or 3 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300378 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300378() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 2, 3);
  }
}
