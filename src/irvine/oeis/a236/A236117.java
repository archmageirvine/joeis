package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236117
 * @author Gregory Morse
 */
public class A236117 extends ArraySelector {

  /** Construct the sequence. */
  public A236117() {
    super(1, new RankedBlockColorArray(4, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
