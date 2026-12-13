package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188841 Number of n X 7 binary arrays without the pattern 0 1 diagonally or vertically.
 * @author Gregory Morse
 */
public class A188841 extends ArraySelector {

  /** Construct the sequence. */
  public A188841() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
