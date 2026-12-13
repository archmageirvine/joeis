package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236701
 * @author Gregory Morse
 */
public class A236701 extends ArraySelector {

  /** Construct the sequence. */
  public A236701() {
    super(1, new RankedBlockColorArray(3, 0, 1, -1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
