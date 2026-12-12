package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206509
 * @author Gregory Morse
 */
public class A206509 extends ArraySelector {

  /** Construct the sequence. */
  public A206509() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.MONOTONE), 1, 1, n -> new int[] {n, 5}, true);
  }
}
