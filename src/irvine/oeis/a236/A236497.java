package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236497
 * @author Gregory Morse
 */
public class A236497 extends ArraySelector {

  /** Construct the sequence. */
  public A236497() {
    super(1, new RankedBlockColorArray(4, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
