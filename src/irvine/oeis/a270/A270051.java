package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A270051
 * @author Gregory Morse
 */
public class A270051 extends ArraySelector {

  /** Construct the sequence. */
  public A270051() {
    super(1, new SinglePairSumArray(5, 4, Directions.VERTICAL, true), 1, n -> new int[] {n, n});
  }
}
