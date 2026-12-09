package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297320 Number of 7Xn 0..1 arrays with every 1 horizontally or antidiagonally adjacent to 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A297320 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297320() {
    super(7, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 1, 2);
  }
}
