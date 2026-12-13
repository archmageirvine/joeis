package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236448
 * @author Gregory Morse
 */
public class A236448 extends ArraySelector {

  /** Construct the sequence. */
  public A236448() {
    super(1, new RankedBlockColorArray(4, -1, 0, 0, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
