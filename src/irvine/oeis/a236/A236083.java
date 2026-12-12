package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236083
 * @author Gregory Morse
 */
public class A236083 extends ArraySelector {

  /** Construct the sequence. */
  public A236083() {
    super(1, new RankedBlockColorArray(4, -1, 0, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
