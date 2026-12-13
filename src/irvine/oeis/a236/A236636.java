package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236636
 * @author Gregory Morse
 */
public class A236636 extends ArraySelector {

  /** Construct the sequence. */
  public A236636() {
    super(1, new RankedBlockColorArray(3, 1, 0, 1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
