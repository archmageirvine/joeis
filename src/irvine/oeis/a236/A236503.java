package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236503
 * @author Gregory Morse
 */
public class A236503 extends ArraySelector {

  /** Construct the sequence. */
  public A236503() {
    super(1, new RankedBlockColorArray(4, 1, -1, 0, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
