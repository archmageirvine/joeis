package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236017
 * @author Gregory Morse
 */
public class A236017 extends ArraySelector {

  /** Construct the sequence. */
  public A236017() {
    super(1, new RankedBlockColorArray(3, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 7}, true);
  }
}
