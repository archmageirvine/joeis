package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188700 Number of n X 3 binary arrays without the pattern 0 0 diagonally or vertically.
 * @author Gregory Morse
 */
public class A188700 extends ArraySelector {

  /** Construct the sequence. */
  public A188700() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "00", "00", "", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
