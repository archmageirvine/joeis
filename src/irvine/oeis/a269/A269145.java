package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269145 Number of n X n 0..3 arrays with some element plus some horizontally, antidiagonally or vertically adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269145 extends ArraySelector {

  /** Construct the sequence. */
  public A269145() {
    super(1, new SinglePairSumArray(4, 3, Directions.VERTICAL_ANTIDIAGONAL, true), 1, n -> new int[] {n, n});
  }
}
