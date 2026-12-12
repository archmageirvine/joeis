package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236698
 * @author Gregory Morse
 */
public class A236698 extends ArraySelector {

  /** Construct the sequence. */
  public A236698() {
    super(1, new RankedBlockColorArray(3, 0, 1, -1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
