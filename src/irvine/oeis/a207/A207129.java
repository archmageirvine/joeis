package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207129 Number of n X 3 0..3 arrays avoiding the pattern z z+1 z in any row or column.
 * @author Gregory Morse
 */
public class A207129 extends ArraySelector {

  /** Construct the sequence. */
  public A207129() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "HV", new int[] {1, 0}), 1, n -> new int[] {n, 3});
  }
}
