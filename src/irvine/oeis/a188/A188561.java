package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188561 Number of nX3 binary arrays without the pattern 1 1 1 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A188561 extends ArraySelector {

  /** Construct the sequence. */
  public A188561() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "111", "111", "111", "", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
