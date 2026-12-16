package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269759 Number of n X n 0..5 arrays with some element plus some horizontally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269759 extends ArraySelector {

  /** Construct the sequence. */
  public A269759() {
    super(1, new SinglePairSumArray(6, 5, Directions.VERTICAL, true), 1, n -> new int[] {n, n});
  }
}
