package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A270110
 * @author Gregory Morse
 */
public class A270110 extends ArraySelector {

  /** Construct the sequence. */
  public A270110() {
    super(1, new SinglePairSumArray(8, 7, Directions.VERTICAL, true), 1, n -> new int[] {n, n});
  }
}
