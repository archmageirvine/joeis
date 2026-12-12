package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206103
 * @author Gregory Morse
 */
public class A206103 extends ArraySelector {

  /** Construct the sequence. */
  public A206103() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE_BOTH), 1, 1, n -> new int[] {n, 2}, true);
  }
}
