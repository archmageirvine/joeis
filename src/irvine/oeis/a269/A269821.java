package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269821 Number of n X n 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269821 extends ArraySelector {

  /** Construct the sequence. */
  public A269821() {
    super(1, new SinglePairSumArray(5, 4, Directions.KING, true), 1, n -> new int[] {n, n});
  }
}
