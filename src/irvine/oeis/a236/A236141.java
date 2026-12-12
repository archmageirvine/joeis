package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236141
 * @author Gregory Morse
 */
public class A236141 extends ArraySelector {

  /** Construct the sequence. */
  public A236141() {
    super(1, new RankedBlockColorArray(4, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
