package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206540
 * @author Gregory Morse
 */
public class A206540 extends ArraySelector {

  /** Construct the sequence. */
  public A206540() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, 6}, true);
  }
}
