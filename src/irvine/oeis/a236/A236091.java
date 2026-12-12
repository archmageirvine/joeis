package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236091
 * @author Gregory Morse
 */
public class A236091 extends ArraySelector {

  /** Construct the sequence. */
  public A236091() {
    super(1, new RankedBlockColorArray(3, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
