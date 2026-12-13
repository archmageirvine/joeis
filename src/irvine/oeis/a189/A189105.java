package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189105 Number of n X 3 binary arrays without the pattern 1 1 0 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A189105 extends ArraySelector {

  /** Construct the sequence. */
  public A189105() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "", "110", "110", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
