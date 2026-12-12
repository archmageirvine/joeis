package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236028
 * @author Gregory Morse
 */
public class A236028 extends ArraySelector {

  /** Construct the sequence. */
  public A236028() {
    super(1, new RankedBlockColorArray(3, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
