package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236139
 * @author Gregory Morse
 */
public class A236139 extends ArraySelector {

  /** Construct the sequence. */
  public A236139() {
    super(1, new RankedBlockColorArray(4, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
