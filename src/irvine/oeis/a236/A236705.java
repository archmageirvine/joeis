package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236705
 * @author Gregory Morse
 */
public class A236705 extends ArraySelector {

  /** Construct the sequence. */
  public A236705() {
    super(1, new RankedBlockColorArray(3, 0, -1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
