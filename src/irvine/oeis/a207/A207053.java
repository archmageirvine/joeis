package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207053 Number of nX4 0..3 arrays avoiding the pattern z-1 z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207053 extends ArraySelector {

  /** Construct the sequence. */
  public A207053() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "HV", new int[] {0, 1}), 1, n -> new int[] {n, 4});
  }
}
