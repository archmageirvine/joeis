package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236643
 * @author Gregory Morse
 */
public class A236643 extends ArraySelector {

  /** Construct the sequence. */
  public A236643() {
    super(1, new RankedBlockColorArray(3, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
