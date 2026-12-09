package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207530 Number of nX3 0..3 arrays avoiding the patterns z z+1 z or z z-1 z in any row or column.
 * @author Gregory Morse
 */
public class A207530 extends ArraySelector {

  /** Construct the sequence. */
  public A207530() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "HV", new int[] {-1, 0}, new int[] {1, 0}), 1, n -> new int[] {n, 3});
  }
}
