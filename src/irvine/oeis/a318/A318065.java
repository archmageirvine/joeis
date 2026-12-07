package irvine.oeis.a318;

import irvine.oeis.KingNeighborArray;

/**
 * A318065 Number of nX5 0..1 arrays with every element unequal to 1, 2, 3 or 4 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A318065 extends KingNeighborArray {

  /** Construct the sequence. */
  public A318065() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, false, 1, 2, 3, 4);
  }
}
