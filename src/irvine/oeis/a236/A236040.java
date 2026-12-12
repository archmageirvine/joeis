package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236040
 * @author Gregory Morse
 */
public class A236040 extends ArraySelector {

  /** Construct the sequence. */
  public A236040() {
    super(1, new RankedBlockColorArray(4, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 4}, true);
  }
}
