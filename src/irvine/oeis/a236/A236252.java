package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236252
 * @author Gregory Morse
 */
public class A236252 extends ArraySelector {

  /** Construct the sequence. */
  public A236252() {
    super(1, new RankedBlockColorArray(4, 0, 1, 1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
