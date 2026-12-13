package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236613
 * @author Gregory Morse
 */
public class A236613 extends ArraySelector {

  /** Construct the sequence. */
  public A236613() {
    super(1, new RankedBlockColorArray(3, 0, 0, 1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
