package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188838 Number of n X 4 binary arrays without the pattern 0 1 diagonally or vertically.
 * @author Gregory Morse
 */
public class A188838 extends ArraySelector {

  /** Construct the sequence. */
  public A188838() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "", true),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
