package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206534
 * @author Gregory Morse
 */
public class A206534 extends ArraySelector {

  /** Construct the sequence. */
  public A206534() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, n}, true);
  }
}
