package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236656
 * @author Gregory Morse
 */
public class A236656 extends ArraySelector {

  /** Construct the sequence. */
  public A236656() {
    super(1, new RankedBlockColorArray(4, 0, 1, 1, 0), 1, 1, n -> new int[] {n, 3}, true);
  }
}
