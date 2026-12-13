package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236315
 * @author Gregory Morse
 */
public class A236315 extends ArraySelector {

  /** Construct the sequence. */
  public A236315() {
    super(1, new RankedBlockColorArray(4, -1, 1, 0, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
