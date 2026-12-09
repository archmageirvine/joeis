package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207286 Number of nX4 0..3 arrays avoiding the pattern z-2 z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207286 extends ArraySelector {

  /** Construct the sequence. */
  public A207286() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "HV", new int[] {1, 2}), 1, n -> new int[] {n, 4});
  }
}
