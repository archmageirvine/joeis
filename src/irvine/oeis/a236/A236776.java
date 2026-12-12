package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236776
 * @author Gregory Morse
 */
public class A236776 extends ArraySelector {

  /** Construct the sequence. */
  public A236776() {
    super(1, new RankedBlockColorArray(3, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
