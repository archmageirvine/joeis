package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236324
 * @author Gregory Morse
 */
public class A236324 extends ArraySelector {

  /** Construct the sequence. */
  public A236324() {
    super(1, new RankedBlockColorArray(2, 0, 1, 1, 0), 1, 1, n -> new int[] {n, 2}, true);
  }
}
