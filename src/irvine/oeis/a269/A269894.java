package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269894 Number of n X n 0..6 arrays with some element plus some horizontally or vertically adjacent neighbor totalling six exactly once.
 * @author Gregory Morse
 */
public class A269894 extends ArraySelector {

  /** Construct the sequence. */
  public A269894() {
    super(1, new SinglePairSumArray(7, 6, Directions.VERTICAL, true), 1, n -> new int[] {n, n});
  }
}
