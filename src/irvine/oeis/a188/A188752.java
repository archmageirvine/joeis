package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188752 Number of 7Xn binary arrays without the pattern 1 1 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A188752 extends ArraySelector {

  /** Construct the sequence. */
  public A188752() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "111", "111", "111", true),
      1, 1, n -> new int[] {7, n}, true);
  }
}
