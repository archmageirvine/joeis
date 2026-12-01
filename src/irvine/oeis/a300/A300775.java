package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray;

/**
 * A300775 Number of nX7 0..1 arrays with every element equal to 2, 3, 4 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300775 extends KingNeighborArray {

  /** Construct the sequence. */
  public A300775() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, 2, 3, 4, 6);
  }
}
