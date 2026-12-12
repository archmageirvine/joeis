package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236039
 * @author Gregory Morse
 */
public class A236039 extends ArraySelector {

  /** Construct the sequence. */
  public A236039() {
    super(1, new RankedBlockColorArray(4, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 3}, true);
  }
}
