package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269102
 * @author Gregory Morse
 */
public class A269102 extends ArraySelector {

  /** Construct the sequence. */
  public A269102() {
    super(1, new SinglePairSumArray(4, 3, Directions.VERTICAL, false), 1, n -> new int[] {n, n});
  }
}
