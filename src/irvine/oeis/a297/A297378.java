package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297378 Number of 5Xn 0..1 arrays with every 1 horizontally or antidiagonally adjacent to 0, 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A297378 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297378() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 0, 1, 2);
  }
}
