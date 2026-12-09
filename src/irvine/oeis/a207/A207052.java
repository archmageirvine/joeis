package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207052 Number of n X 3 0..3 arrays avoiding the pattern z-1 z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207052 extends ArraySelector {

  /** Construct the sequence. */
  public A207052() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "HV", new int[] {0, 1}), 1, n -> new int[] {n, 3});
  }
}
