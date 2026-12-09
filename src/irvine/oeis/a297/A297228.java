package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A297228 Number of 6Xn 0..1 arrays with every 1 horizontally or antidiagonally adjacent to 1 neighboring 1s.
 * @author Gregory Morse
 */
public class A297228 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297228() {
    super(6, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 1);
  }
}
