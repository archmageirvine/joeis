package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206101
 * @author Gregory Morse
 */
public class A206101 extends ArraySelector {

  /** Construct the sequence. */
  public A206101() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, n}, true);
  }
}
