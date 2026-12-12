package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236014
 * @author Gregory Morse
 */
public class A236014 extends ArraySelector {

  /** Construct the sequence. */
  public A236014() {
    super(1, new RankedBlockColorArray(3, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
