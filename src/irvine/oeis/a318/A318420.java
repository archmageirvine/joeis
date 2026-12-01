package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318420 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318420 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318420() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 0, 2, 3, 6);
  }
}
