package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207195 Number of n X n 0..2 arrays avoiding the pattern z-1 z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207195 extends ArraySelector {

  /** Construct the sequence. */
  public A207195() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "HV", new int[] {0, 1}), 1, n -> new int[] {n, n});
  }
}
