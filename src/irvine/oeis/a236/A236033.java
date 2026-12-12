package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236033
 * @author Gregory Morse
 */
public class A236033 extends ArraySelector {

  /** Construct the sequence. */
  public A236033() {
    super(1, new RankedBlockColorArray(3, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 6}, true);
  }
}
