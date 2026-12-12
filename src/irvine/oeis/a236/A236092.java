package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236092
 * @author Gregory Morse
 */
public class A236092 extends ArraySelector {

  /** Construct the sequence. */
  public A236092() {
    super(1, new RankedBlockColorArray(3, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
