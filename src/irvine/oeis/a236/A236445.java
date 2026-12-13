package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236445
 * @author Gregory Morse
 */
public class A236445 extends ArraySelector {

  /** Construct the sequence. */
  public A236445() {
    super(1, new RankedBlockColorArray(4, -1, 0, 0, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
