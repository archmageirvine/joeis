package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236034
 * @author Gregory Morse
 */
public class A236034 extends ArraySelector {

  /** Construct the sequence. */
  public A236034() {
    super(1, new RankedBlockColorArray(3, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 7}, true);
  }
}
