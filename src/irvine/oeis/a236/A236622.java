package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236622
 * @author Gregory Morse
 */
public class A236622 extends ArraySelector {

  /** Construct the sequence. */
  public A236622() {
    super(1, new RankedBlockColorArray(4, 0, 1, 0, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
