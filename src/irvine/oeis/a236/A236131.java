package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236131
 * @author Gregory Morse
 */
public class A236131 extends ArraySelector {

  /** Construct the sequence. */
  public A236131() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
