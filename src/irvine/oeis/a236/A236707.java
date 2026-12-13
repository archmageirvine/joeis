package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236707
 * @author Gregory Morse
 */
public class A236707 extends ArraySelector {

  /** Construct the sequence. */
  public A236707() {
    super(1, new RankedBlockColorArray(3, 0, -1, 1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
