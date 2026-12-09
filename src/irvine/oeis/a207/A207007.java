package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207007 Number of n X n 0..2 arrays avoiding the patterns z z+1 z or z z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207007 extends ArraySelector {

  /** Construct the sequence. */
  public A207007() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "HV", new int[] {-1, 0}, new int[] {1, 0}), 1, n -> new int[] {n, n});
  }
}
