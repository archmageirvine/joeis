package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236495
 * @author Gregory Morse
 */
public class A236495 extends ArraySelector {

  /** Construct the sequence. */
  public A236495() {
    super(1, new RankedBlockColorArray(4, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
