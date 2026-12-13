package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189116 Number of 8Xn binary arrays without the pattern 1 1 0 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A189116 extends ArraySelector {

  /** Construct the sequence. */
  public A189116() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "", "110", "110", true),
      1, 1, n -> new int[] {8, n}, true);
  }
}
