package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236115
 * @author Gregory Morse
 */
public class A236115 extends ArraySelector {

  /** Construct the sequence. */
  public A236115() {
    super(1, new RankedBlockColorArray(4, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
