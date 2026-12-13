package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236037
 * @author Gregory Morse
 */
public class A236037 extends ArraySelector {

  /** Construct the sequence. */
  public A236037() {
    super(1, new RankedBlockColorArray(4, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
