package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188871 Number of nX6 binary arrays without the pattern 0 0 0 antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188871 extends ArraySelector {

  /** Construct the sequence. */
  public A188871() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "000", "", "", "000", true),
      1, 1, n -> new int[] {n, 6}, true);
  }
}
