package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236130
 * @author Gregory Morse
 */
public class A236130 extends ArraySelector {

  /** Construct the sequence. */
  public A236130() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
