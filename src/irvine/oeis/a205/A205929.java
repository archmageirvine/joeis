package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205929
 * @author Gregory Morse
 */
public class A205929 extends ArraySelector {

  /** Construct the sequence. */
  public A205929() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, 2}, true);
  }
}
