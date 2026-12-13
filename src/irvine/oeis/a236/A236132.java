package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236132
 * @author Gregory Morse
 */
public class A236132 extends ArraySelector {

  /** Construct the sequence. */
  public A236132() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
