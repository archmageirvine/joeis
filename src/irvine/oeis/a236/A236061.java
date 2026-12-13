package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236061
 * @author Gregory Morse
 */
public class A236061 extends ArraySelector {

  /** Construct the sequence. */
  public A236061() {
    super(1, new RankedBlockColorArray(3, -1, 0, 1, 0), 1, 1, n -> new int[] {n, 4}, true);
  }
}
