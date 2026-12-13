package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236778
 * @author Gregory Morse
 */
public class A236778 extends ArraySelector {

  /** Construct the sequence. */
  public A236778() {
    super(1, new RankedBlockColorArray(3, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
