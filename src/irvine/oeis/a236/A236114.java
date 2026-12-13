package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236114
 * @author Gregory Morse
 */
public class A236114 extends ArraySelector {

  /** Construct the sequence. */
  public A236114() {
    super(1, new RankedBlockColorArray(4, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
