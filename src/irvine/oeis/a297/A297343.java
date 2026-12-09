package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297343 Number of 6 X n 0..1 arrays with every 1 horizontally or antidiagonally adjacent to 0 or 2 neighboring 1's.
 * @author Gregory Morse
 */
public class A297343 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297343() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 0, 2);
  }
}
