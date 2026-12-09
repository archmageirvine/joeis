package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206696 Number of nX4 0..2 arrays avoiding the pattern z-2 z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A206696 extends ArraySelector {

  /** Construct the sequence. */
  public A206696() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "HV", new int[] {1, 2}), 1, n -> new int[] {n, 4});
  }
}
