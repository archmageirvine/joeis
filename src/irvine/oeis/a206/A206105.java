package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206105
 * @author Gregory Morse
 */
public class A206105 extends ArraySelector {

  /** Construct the sequence. */
  public A206105() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, 4}, true);
  }
}
