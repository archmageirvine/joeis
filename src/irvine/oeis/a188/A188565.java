package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188565 Number of nX7 binary arrays without the pattern 1 1 1 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A188565 extends ArraySelector {

  /** Construct the sequence. */
  public A188565() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "111", "111", "111", "", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
