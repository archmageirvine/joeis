package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236124
 * @author Gregory Morse
 */
public class A236124 extends ArraySelector {

  /** Construct the sequence. */
  public A236124() {
    super(1, new RankedBlockColorArray(4, 0, -1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
