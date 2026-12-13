package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236649
 * @author Gregory Morse
 */
public class A236649 extends ArraySelector {

  /** Construct the sequence. */
  public A236649() {
    super(1, new RankedBlockColorArray(3, -1, -1, 1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
