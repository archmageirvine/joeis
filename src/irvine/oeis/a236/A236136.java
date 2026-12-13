package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236136
 * @author Gregory Morse
 */
public class A236136 extends ArraySelector {

  /** Construct the sequence. */
  public A236136() {
    super(1, new RankedBlockColorArray(4, -1, 1, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
